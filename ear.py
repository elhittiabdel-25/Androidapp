"""Rafiqi's second ear, on a Kaggle GPU: a small network (Whisper's encoder) learns from a big one (w2v-BERT, 606M, MIT) which sounds are said in a recitation.
python ear.py            does everything: fetch, label, teach (one network per GPU), leave ear-<name>.pt and log.txt in OUT
Sound: RetaSy (CC BY 4.0), quran-audio (CC0), Common Voice Arabic (CC0), quran-recitation-errors (MIT), nurlingo (CC BY 4.0), tlog by Tarteel AI (CC BY 4.0)."""
import os,sys,io,json,math,time,glob,re,tarfile,subprocess,pickle,random,collections,unicodedata,traceback
for k,v in (("HF_HUB_DISABLE_PROGRESS_BARS","1"),("TRANSFORMERS_VERBOSITY","error"),("HF_HOME","/tmp/hf"),("TOKENIZERS_PARALLELISM","false")): os.environ.setdefault(k,v)
import numpy as np,torch,torch.nn as nn,torch.nn.functional as F
import multiprocessing as mp
SR=16000; TMP=os.environ.get('TMPD','/tmp/ear'); OUT=os.environ.get('OUT','/kaggle/working'); SMOKE=os.environ.get('SMOKE')=='1'; HOURS=float(os.environ.get('HOURS','6')); T0=float(os.environ.setdefault('T0',str(time.time())))
os.makedirs(TMP,exist_ok=True); os.makedirs(OUT,exist_ok=True); os.chdir(TMP); NG=torch.cuda.device_count()
def say(*a):
    s=f'[{(time.time()-T0)/60:6.1f} min] '+' '.join(map(str,a)); print(s,flush=True); open(OUT+'/log.txt','a').write(s+'\n')
S3="|ءبتثجحخدذرزسشصضطظعغفقكلمنهويںaiuAIU~"; ID={c:i+1 for i,c in enumerate(S3)}; fold=str.maketrans({'ں':'ن','A':'a','I':'i','U':'u'})
def hub(repo,file,kind='dataset'):
    from huggingface_hub import hf_hub_download
    for k in range(5):
        try: return hf_hub_download(repo,file,repo_type=kind)
        except Exception as e: err=e; time.sleep(10*(k+1))
    raise err
def tree(repo): from huggingface_hub import HfApi; return HfApi().list_repo_files(repo,repo_type='dataset')
# ---------------------------------------------------------------- the big network
SH={'َ':'a','ُ':'u','ِ':'i'}; LO={'ا':'A','ۥ':'U','ۦ':'I'}; MARK=set('ڇ۪ـؙۜ '); SAME={'ٲ':'ء','۾':'م'}
def tokens(k,mx,INV):
    """best symbol per 40 ms -> our sounds, [begin, end] of each in s, how sure on average (log)"""
    raw=[]; p=0
    for t,i in enumerate(k):
        if i and i!=p: raw.append([INV[i],t,t])
        elif i: raw[-1][2]=t
        p=i
    out=[]
    for c,a,b in raw:
        if c in MARK: continue
        c=SAME.get(c,c); c=SH.get(c,LO.get(c,c)); q=out[-1] if out else None
        if q and (q[0]==c or (c in 'AIU' and q[0]==c.lower())): q[0]=c; q[2]=b; continue
        out.append([c,a,b])
    out=[o for o in out if o[0] in ID]; return ''.join(o[0] for o in out),np.array([(o[1]*.04+.02,o[2]*.04+.02) for o in out],np.float32).reshape(-1,2),float(mx.mean())
class Big:
    def __init__(s,dev):
        from transformers import Wav2Vec2BertForCTC
        D=os.environ.get('BIG'); s.dev=dev; s.t=torch.float16 if dev!='cpu' else torch.bfloat16
        if not D: D=os.path.dirname(hub('uabbas79/quran-phoneme-w2v-bert','config.json','model')); hub('uabbas79/quran-phoneme-w2v-bert','model.safetensors','model'); hub('uabbas79/quran-phoneme-w2v-bert','vocab.json','model')
        s.INV={v:k for k,v in json.load(open(D+'/vocab.json'))['phonemes'].items()}
        try: s.m=Wav2Vec2BertForCTC.from_pretrained(D,dtype=s.t)
        except TypeError: s.m=Wav2Vec2BertForCTC.from_pretrained(D,torch_dtype=s.t)
        s.m=s.m.to(s.t).eval().to(dev); mel=lambda hz:1127*np.log(1+hz/700); lo,h=mel(20),mel(8000); st=(h-lo)/81; f=mel(np.arange(256)*SR/512); B=np.zeros((80,256),np.float32)
        for m in range(80): l,c,r=lo+m*st,lo+(m+1)*st,lo+(m+2)*st; B[m]=np.maximum(0,np.minimum((f-l)/(c-l),(r-f)/(r-c)))
        s.B=torch.from_numpy(B).to(dev).T; s.w=torch.from_numpy(((0.5-0.5*np.cos(2*np.pi*np.arange(400)/399))**.85).astype(np.float32)).to(dev)
    def feats(s,x): # kaldi's fbank to 8 kHz, normalised as the big network was trained
        f=(torch.from_numpy(x).to(s.dev).float()).unfold(0,400,160); f=f-f.mean(1,keepdim=True); p=torch.cat([f[:,:1],f[:,:-1]],1); f=(f-.97*p)*s.w; P=torch.fft.rfft(f,512)[:,:256].abs()**2; X=torch.log(torch.clamp(P@s.B,min=1.1920928955078125e-7)); v=X.var(0); v=torch.maximum(v,v.median()); return (X-X.mean(0))/torch.sqrt(v+1e-7)
    @torch.no_grad()
    def __call__(s,xs):
        fs=[s.feats(x) for x in xs]; T=max(len(f) for f in fs); T+=T%2; X=torch.ones(len(fs),T,80,device=s.dev); M=torch.zeros(len(fs),T,dtype=torch.long,device=s.dev)
        for k,f in enumerate(fs): X[k,:len(f)]=f; M[k,:len(f)]=1
        M=M[:,1::2]; lp=torch.log_softmax(s.m(input_features=X.reshape(len(fs),T//2,160).to(s.t),attention_mask=M).logits.float(),-1); mx,k=lp.max(-1); n=[max(1,int(math.ceil(int(a)/2))) for a in M.sum(1)]; mx,k=mx.cpu().numpy(),k.cpu().numpy(); return [tokens(k[j][:n[j]],mx[j][:n[j]],s.INV) for j in range(len(xs))]
# ---------------------------------------------------------------- the recordings
def decode(b):
    import soundfile as sf
    try: x,sr=sf.read(io.BytesIO(b),dtype='float32',always_2d=True)
    except Exception:
        y=np.frombuffer(subprocess.run(['ffmpeg','-v','error','-i','-','-ac','1','-ar',str(SR),'-f','s16le','-'],input=b,capture_output=True).stdout,np.int16); return y if len(y)>SR*.4 else None
    x=x.mean(1)
    if sr!=SR:
        try: import soxr; x=soxr.resample(x,sr,SR)
        except ImportError: from scipy.signal import resample_poly; g=math.gcd(sr,SR); x=resample_poly(x,SR//g,sr//g)
    return (np.clip(x,-1,1)*32767).astype(np.int16) if SR*.4<len(x)<SR*42 else None
def job(a): meta,b=a; y=decode(b); return None if y is None else (meta,y)
SUR={'Al-Faatihah':1,'Al-NABAA':78,'Al-Qadr':97,'Al-Asr':103,'Al-Humazah':104,'Al-Fil':105,'Quraish':106,'Al-Maaoon':107,'Al-Kauthar':108,'Al-Kafiroon':109,'An-Nasr':110,'Al-Masad':111,'Al-Ikhlas':112,'Al-Falaq':113,'An-Nas':114,'Ayat al-Kursi':2}
def retasy():
    import pyarrow.parquet as pq; L=[]
    P=[hub('RetaSy/quranic_audio_dataset',f'data/train-0000{i}-of-00003.parquet') for i in range(1 if SMOKE else 3)] if not os.environ.get('LOCAL') else [os.environ['LOCAL']+'/retasy0.parquet']
    lab=('correct','in_correct'); T=set(); n=0
    for p in P:
        for b in pq.ParquetFile(p).iter_batches(batch_size=512,columns=['reciter_id','final_label']):
            for r in b.to_pylist():
                if r['final_label'] in lab and r['reciter_id'] not in (None,'Unknown'): T.add(r['reciter_id'])
    for p in P:
        for b in pq.ParquetFile(p).iter_batches(batch_size=64):
            for r in b.to_pylist():
                n+=1
                if r['Surah'] not in SUR or not r['audio']['bytes']: continue
                w=r['reciter_id']; yield dict(id=f'r{n:04d}',voice='o:'+(w if w and w!='Unknown' else f'r{n:04d}'),test=r['final_label'] in lab or w in T,label=r['final_label']),r['audio']['bytes']
                if SMOKE and n>400: return
def errors():
    import pyarrow.parquet as pq,requests
    b=requests.get('https://huggingface.co/api/datasets/sobolev210/quran-recitation-errors/parquet/default/train/0.parquet',timeout=300); b.raise_for_status()
    for k,r in enumerate(pq.ParquetFile(io.BytesIO(b.content)).read().to_pylist()):
        if r['audio']['bytes']: yield dict(id=f'e:{k}',voice='e:'+r['recording_id']),r['audio']['bytes']
def learners():
    import pyarrow.parquet as pq
    for f in tree('nurlingo/quran-recitation-detect-split'):
        if f.endswith('.parquet'):
            for r in pq.ParquetFile(hub('nurlingo/quran-recitation-detect-split',f)).read().to_pylist():
                b=r['audio']['bytes'] if isinstance(r['audio'],dict) else None
                if b: yield dict(id='n:'+str(r['case_id']),voice='n:'+str(r['reciter'])),b
def speech(hours):
    """Common Voice, Arabic: as many people as possible, none for long"""
    R='fsicoli/common_voice_22_0'; rows={}
    for s in (['dev'] if SMOKE else ['train','dev','test','other']):
        H=None
        for l in open(hub(R,f'transcript/ar/{s}.tsv'),encoding='utf-8'):
            c=l.rstrip('\n').split('\t')
            if H is None: H={k:i for i,k in enumerate(c)}; continue
            if len(c)>H['sentence']: rows[c[H['path']]]=(s,c[H['client_id']][:16],c[H['sentence']])
    by=collections.defaultdict(list); [by[v[1]].append(k) for k,v in rows.items()]; rnd=random.Random(1); pick=set(); left=int(hours*3600/4.3); [rnd.shuffle(v) for v in by.values()]; n=0
    while len(pick)<left and any(len(v)>n for v in by.values()):
        for v in by.values():
            if len(v)>n and len(pick)<left: pick.add(v[n])
        n+=1
    say('Common Voice:',len(rows),'clips of',len(by),'people; taking',len(pick),', at most',n,'each')
    for f in tree(R):
        if f.startswith('audio/ar/') and f.split('/')[2] in {rows[p][0] for p in pick}:
            with tarfile.open(hub(R,f)) as t:
                for m in t:
                    k=os.path.basename(m.name)
                    if k in pick: yield dict(id='c:'+k,voice='c:'+rows[k][1],text=rows[k][2]),t.extractfile(m).read()
VOICES={"AbdulSamad":[0,1,2,3,4],"Abdul_Basit_Mujawwad":[5,6,7,8,9,10],"Abdul_Basit_Murattal":[10,11,12,13,14,15],"Abdullah_Basfar":[20,21,22,23,24,25],"Abdullah_Matroud":[25,26,27,28,29,30],"Abdurrahmaan_As-Sudais":[30,31,32,33,34,35],"Abu_Bakr_Ash-Shaatree":[35,36,37,38,39,40],"Ahmed_Neana":[41,42,43,44,45],"Ahmed_ibn_Ali_al-Ajamy":[46,47,48,49,50,51],"Akram_AlAlaqimy":[51,52,53,54,55,56],"Alafasy":[56,57,58,59,60,61],"Ali_Hajjaj_AlSuesy":[61,62,63,64,65,66],"Ali_Jaber":[66,67,68,69,70,71],"Fares_Abbad":[71,72,73,74,75,76],"Ghamadi":[76,77,78,79,80,81],"Hani_Rifai":[81,82,83,84,85,86],"Hudhaify":[87,88,89,90,91],"Husary":[92,93,94,95,96,97],"Husary_Muallim":[97,98,99,100,101,102],"Ibrahim_Akhdar":[102,103,104,105,106,107],"Karim_Mansoori":[107,108,109,110,111,112],"Khaalid_Abdullaah_al-Qahtaanee":[112,113,114,115,116,117],"Maher_AlMuaiqly":[117,118,119,120,121,122],"Menshawi":[122,123,124,125,126,127],"Minshawy_Mujawwad":[128,129,130,131,132],"Minshawy_Murattal":[133,134,135,136,137],"Mohammad_al_Tablaway":[138,139,140,141,142,143],"Muhammad_AbdulKareem":[143,144,145,146,147,148],"Muhammad_Ayyoub":[148,149,150,151,152,153],"Muhammad_Jibreel":[153,154,155,156,157,158],"Muhsin_Al_Qasim":[158,159,160,161,162,163],"Nasser_Alqatami":[163,164,165,166,167,168],"Parhizgar":[168,169,170,171,172,173],"Sahl_Yassin":[174,175,176,177,178],"Salaah_AbdulRahman_Bukhatir":[179,180,181,182,183,184],"Salah_Al_Budair":[184,185,186,187,188,189],"Saood_ash-Shuraym":[189,190,191,192,193,194],"Yaser_Salamah":[194,195,196,197,198,199],"Yasser_Ad-Dussary":[199,200,201,202,203,204],"akhdar-ayat":[204,205,206,207,208,209],"ayyoub-ayat":[215,216,217,218,219],"aziz_alili":[220,221,222,223,224,225],"khalefa_al_tunaiji":[225,226,227,228,229,230],"mahmoud_ali_al_banna":[230,231,232,233,234,235],"muhanna-ayat":[235,236,237,238,239,240],"الحذيفي-ايات":[250,251,252,253,254,255]}
TEST=re.compile('Husary|Maher|Qatami|Dussary|Ayyoub|ayyoub|Jibreel|Shuraym')
def reciters(minutes,test):
    """verses of each reciter of quran-audio, from two places of the Quran"""
    import pyarrow.parquet as pq; from concurrent.futures import ThreadPoolExecutor; W=[]; got=collections.Counter()
    for v,k in VOICES.items():
        if bool(TEST.search(v))==test: W+=[(v,i) for i in random.Random(v).sample(k,min(len(k),1 if SMOKE else 2))]
    random.Random(3).shuffle(W); W=W[:2] if SMOKE else W; left=collections.Counter(i for _,i in W) # neighbours share a file: it goes after its last use
    def get(w):
        try: return w,hub('fawazahmed0/quran-audio',f'data/train-{w[1]:05d}-of-00261.parquet')
        except Exception as e: say('shard',w,str(e)[:120]); return w,None
    with ThreadPoolExecutor(4) as ex:
        for (v,i),p in ex.map(get,W):
            left[i]-=1
            if not p: continue
            f=pq.ParquetFile(p); G=list(range(f.num_row_groups)); random.Random(i).shuffle(G); stop=got[v]+minutes*30
            for g in G:
                if got[v]>=stop: break
                for r in f.read_row_group(g,columns=['audio','reciter','chapter','verse']).to_pylist():
                    b=r['audio']['bytes']
                    if r['reciter']!=v or not b or not r['verse'] or len(b)>700000 or got[v]>=stop: continue
                    got[v]+=len(b)/14000; yield dict(id=f"{v}:{r['chapter']}:{r['verse']}",voice='q:'+v,sa=(int(r['chapter']),int(r['verse']))),b
            del f
            if not left[i]: os.remove(os.path.realpath(p))
def phones(limit=None):
    """tarteel-ai/tlog: people reciting to their phones. phones.py chose them and put them beside this notebook; who recited is not known"""
    import pyarrow.parquet as pq; n=0
    for f in sorted(glob.glob(os.environ.get('PHONES','/kaggle/input/**/phones-*.parquet'),recursive=True)):
        for b in pq.ParquetFile(f).iter_batches(batch_size=128):
            for r in b.to_pylist():
                n+=1; yield dict(id='p:'+r['id'],voice='p:'+r['id'],sa=(r['s'],r['a']),far=.35,test=r['test']),r['flac']
                if limit and n>=limit: return
def fetch(name,gen,limit=None):
    """-> <name>.i16 and what is in it"""
    from concurrent.futures import ThreadPoolExecutor
    I=[]; n=0; t=time.time(); q=collections.deque()
    with open(name+'.i16','wb') as f, ThreadPoolExecutor(os.cpu_count()) as P: # threads: the decoders let go of Python's lock
        def take():
            nonlocal n
            o=q.popleft().result()
            if o: m,y=o; y.tofile(f); I.append(dict(m,at=n,n=len(y))); n+=len(y)
        for a in gen:
            q.append(P.submit(job,a))
            if len(q)>=64: take()
            if limit and n>limit*3600*SR: break
        while q: take()
    say(name,len(I),'recordings',round(n/SR/3600,2),'h of',len({i['voice'] for i in I}),'voices in',round(time.time()-t),'s'); pickle.dump(I,open(name+'.raw','wb')); return I
def label(rank,of,names,q):
    dev=f'cuda:{rank}' if NG else 'cpu'; B=Big(dev)
    for name in names:
        X=np.memmap(name+'.i16',np.int16,'r'); I=pickle.load(open(name+'.raw','rb')); o=sorted(range(len(I)),key=lambda k:I[k]['n'])[::-1][rank::of]; out={}; b=[]; cap=(240 if NG else 60)*SR
        def go(b):
            for k,r in zip(b,B([np.asarray(X[I[k]['at']:I[k]['at']+I[k]['n']]) for k in b])): out[k]=r
        for k in o:
            if b and I[b[0]]['n']*(len(b)+1)>cap: go(b); b=[]
            b.append(k)
        if b: go(b)
        pickle.dump(out,open(f'{name}.lab{rank}','wb'))
    q.put(rank)
def dist(a,b):
    p=np.arange(len(b)+1); b=np.array(list(b)) if len(b) else np.zeros(0,'U1')
    for i,x in enumerate(a):
        m=np.minimum(p[1:]+1,p[:-1]+(b!=x)); q=np.empty_like(p); q[0]=i+1
        for j in range(len(b)): q[j+1]=min(m[j],q[j]+1)
        p=q
    return int(p[-1])
once=lambda s:''.join(c for c,p in zip(s,' '+s) if c!=p)
def bones(t): # the letters of a written sentence without what its writing leaves open
    t=''.join(c for c in unicodedata.normalize('NFKD',t) if not unicodedata.combining(c)); t=re.sub('[ى]','',t); return once(''.join(c for c in t if c in 'بتثجحخدذرزسشصضطظعغفقكلمنهوي'))
def heard(s): return once(''.join({'U':'و','I':'ي','ں':'ن'}.get(c,c) for c in s if c in 'بتثجحخدذرزسشصضطظعغفقكلمنهويںUI'))
def keep(names,REF):
    """what the big network heard, where it was sure and close to what is known of the text"""
    for name in names:
        I=pickle.load(open(name+'.raw','rb')); L={}; [L.update(pickle.load(open(f,'rb'))) for f in sorted(glob.glob(name+'.lab*'))]; out=[]; why=collections.Counter(); D=[]
        for k,i in enumerate(I):
            if k not in L: why['no label']+=1; continue
            s,t,c=L[k]; rate=len(s)/(i['n']/SR); i=dict(i,said=s,t=t,sure=c)
            if len(s)<2 or rate>28: why['empty']+=1; continue
            if (not i.get('test') or 'far' in i) and c<-.13: why['unsure']+=1; continue
            if 'sa' in i:
                r=REF.get(tuple(i['sa']))
                if not r: why['no text']+=1; continue
                w=r['p'].split('|'); d=dist((''.join(w[:-1])+r['we']).translate(fold),s.translate(fold))/max(1,len(s)); D.append(d)
                if d>i.get('far',.10): why['far from the text']+=1; continue
            if 'text' in i:
                a,b=bones(i['text']),heard(s); d=dist(a,b)/max(1,len(a)); D.append(d)
                if d>.22: why['far from the text']+=1; continue
            out.append(i)
        pickle.dump(out,open(name+'.pkl','wb')); say(name,'kept',len(out),'of',len(I),round(sum(i['n'] for i in out)/SR/3600,2),'h',dict(why),'distance from the text',np.percentile(D,[10,25,50,75]).round(3).tolist() if D else '')
        for i in out[:3]: say('   ',i.get('text',i.get('sa',i['id'])),'|',i['said'][:90],round(i['sure'],3))
# ---------------------------------------------------------------- endless sound out of it: whole, or cut and mixed so that the text can't be guessed
class Source:
    def __init__(s,name,want=lambda i:True):
        s.x=np.memmap(name+'.i16',np.int16,'r'); s.I=[]; s.by={}
        for i in pickle.load(open(name+'.pkl','rb')):
            if not want(i): continue
            a,b=i['t'][:,0],i['t'][:,1]; n=i['n']; lo=np.r_[max(0,a[0]-.12),np.maximum((b[:-1]+a[1:])/2,a[1:]-.08),min(n/SR,b[-1]+.18)]; ids=np.array([ID[c] for c in i['said']],np.int16)
            s.by.setdefault(i['voice'],[]).append(len(s.I)); s.I.append((i['at'],n,ids,np.clip((np.maximum.accumulate(lo)*SR).astype(np.int64),0,n)))
        s.voices=list(s.by); w=np.array([sum(s.I[k][1] for k in s.by[v])**.5 for v in s.voices]); s.cum=np.cumsum(w/w.sum())
    def voice(s,rng): return s.voices[min(len(s.voices)-1,int(np.searchsorted(s.cum,rng.random())))]
    def run(s,k,rng,sec):
        at,_,ids,cut=s.I[k]; n=len(ids); a=0 if cut[-1]-cut[0]<=sec*SR else int(rng.integers(0,n)); b=int(np.searchsorted(cut,cut[a]+sec*SR,'right'))-1; b=max(a+1,min(n,b)); return np.asarray(s.x[at+cut[a]:at+cut[b]],np.float32)/32768,ids[a:b]
def level(p): return float(np.sqrt(np.mean(p*p)+1e-9))
def sample(S,share,rng,sec,whole=.4,bend=.6):
    s=S[int(np.searchsorted(np.cumsum(share),rng.random()))]; v=s.voice(rng); f=float(np.exp(rng.uniform(np.log(.82),np.log(1.22)))) if rng.random()<bend else 1.; left=int(sec*f*SR); full=left; x=np.zeros(left,np.float32); ids=[]; mode=rng.random(); g=None; p=int(rng.uniform(.02,.4)*SR) if rng.random()<.5 else 0; miss=0
    while (left:=full-p)>.25*SR and miss<6:
        if mode>=whole and rng.random()<.25: v=s.voice(rng)
        L=s.by[v]; y,i=s.run(L[int(rng.integers(len(L)))],rng,left/SR if mode<whole else min(left/SR,float(np.exp(rng.uniform(np.log(.25),np.log(1.6))))))
        if len(y)>left or len(y)<400: miss+=1; continue
        g=g or level(y); y=y*min(4,max(.25,g/level(y))); h=min(80,p,len(y))
        if h: r=np.linspace(0,1,h,dtype=np.float32); x[p-h:p]=x[p-h:p]*(1-r)+y[:h]*r; y=y[h:]
        x[p:p+len(y)]=y; p+=len(y); ids.append(i)
        if rng.random()<.12: p+=int(rng.uniform(.1,.7)*SR)
    n=int(sec*SR)
    if f!=1: x=np.interp(np.arange(n)*f,np.arange(full),x).astype(np.float32)
    x=x[:n] if len(x)>=n else np.r_[x,np.zeros(n-len(x),np.float32)]; m=np.abs(x).max()+1e-6; return (x/m*32000).astype(np.int16),np.concatenate(ids) if ids else np.zeros(1,np.int16)+1
class Endless(torch.utils.data.IterableDataset):
    def __init__(s,parts,share,total,seed): s.parts,s.share,s.total,s.seed=parts,share,total,seed
    def __iter__(s):
        w=torch.utils.data.get_worker_info(); rng=np.random.default_rng([s.seed,w.id if w else 0]); torch.set_num_threads(1); S=[Source(n,lambda i:not i.get('test')) for n in s.parts]; k=[(x,h) for x,h in zip(S,s.share) if len(x.I)]; S=[x for x,_ in k]; sh=np.array([h for _,h in k]); sh/=sh.sum()
        while True:
            sec=float(rng.choice([1.6,2.,2.4,2.8,3.2,4.,5.,7.])); B=max(4,int(s.total/sec)); it=[sample(S,sh,rng,sec) for _ in range(B)]; L=np.array([len(i) for _,i in it]); y=np.zeros((B,L.max()),np.int64); [y.__setitem__((j,slice(0,len(i))),i) for j,(_,i) in enumerate(it)]
            yield torch.from_numpy(np.stack([x for x,_ in it])),torch.from_numpy(y),torch.from_numpy(L)
class Rooms:
    """rooms, microphones, noise and other people, on the GPU"""
    def __init__(s,dev):
        s.dev=dev; f=torch.arange(1<<17,device=dev); nodes=np.log([50,150,400,1000,2500,5000,8000]); s.nodes=torch.tensor(nodes,device=dev,dtype=torch.float32)
    def __call__(s,x):
        B,N=x.shape; dev=s.dev; U=lambda a,b,k=1:torch.rand(B,k,device=dev)*(b-a)+a; on=lambda p:(torch.rand(B,1,device=dev)<p).float(); m=1
        while m<N+4800: m*=2
        x=x.float()/32768; X=torch.fft.rfft(x,m); f=torch.arange(m//2+1,device=dev)*SR/m; t=torch.arange(4800,device=dev)[None]
        ir=torch.randn(B,4800,device=dev)*torch.exp(-t/(U(.015,.09)*SR))*U(.01,.09)*on(.5); ir[:,0]=1; X=X*torch.fft.rfft(ir,m)
        lf=torch.log(f.clamp(min=50.,max=8000.)); j=torch.searchsorted(s.nodes,lf.contiguous()).clamp(1,6); u=(lf-s.nodes[j-1])/(s.nodes[j]-s.nodes[j-1]); G=U(-7,7,7); eq=10**((G[:,j-1]*(1-u)+G[:,j]*u)/20); H=eq/(1+(U(40,250)/f.clamp(min=1.))**4)/(1+(f/U(3400,7900))**8); k=on(.75); X=X*(1+k*(H-1))
        y=torch.fft.irfft(X,m)[:,:N]; rms=lambda z:z.pow(2).mean(1,keepdim=True).add(1e-9).sqrt(); e=rms(y)
        z=torch.fft.irfft(torch.fft.rfft(torch.randn(B,N,device=dev))*torch.arange(N//2+1,device=dev).mul(SR/N).clamp(min=40.)[None]**(-U(0,1.)),N); y=y+on(.8)*z/rms(z)*e*10**(-U(8,45)/20)
        o=torch.roll(y,1,0); y=y+on(.12)*o/rms(o)*e*10**(-U(14,34)/20)
        hum=torch.sin(2*math.pi*U(48,62)*torch.arange(N,device=dev)[None]/SR); y=y+on(.08)*hum*e*10**(-U(5,30)/20)
        h=on(.12); y=h*torch.tanh(y/e*U(.3,1.3))+(1-h)*y; return y/(y.abs().amax(1,keepdim=True)+1e-6)*10**(U(-30,0)/20)
# ---------------------------------------------------------------- the small network
def mel_bank(warp=1.,n=80,nfft=400):
    fs=200/3; hz=lambda m:np.where(m<15,m*fs,1000*np.exp(np.log(6.4)/27*(m-15))); top=15+np.log(8)*27/np.log(6.4); f=np.minimum(hz(np.linspace(0,top,n+2))*warp,SR/2); f=np.maximum.accumulate(f+np.arange(n+2)*1e-6); x=np.arange(nfft//2+1)*SR/nfft
    B=np.maximum(0,np.minimum((x[None]-f[:-2,None])/(f[1:-1]-f[:-2])[:,None],(f[2:,None]-x[None])/(f[2:]-f[1:-1])[:,None])); return (B*(2/np.maximum(f[2:]-f[:-2],1.))[:,None]).astype(np.float32)
class Mel:
    def __init__(s,dev): s.W=np.linspace(.88,1.12,13); s.B=torch.from_numpy(np.stack([mel_bank(w) for w in s.W])).to(dev); s.w=torch.hann_window(400,device=dev); s.dev=dev
    def __call__(s,x,bend=False):
        p=torch.stft(x,400,160,window=s.w,center=True,pad_mode='constant',return_complex=True)[...,:-1].abs()**2; k=torch.randint(0,13,(len(x),),device=s.dev) if bend else None
        if k is not None: k=torch.where(torch.rand(len(x),device=s.dev)<.5,k,torch.full_like(k,6))
        m=torch.clamp((s.B[k] if bend else s.B[6])@p,min=1e-10).log10(); m=torch.maximum(m,m.amax((1,2),keepdim=True)-8); return (m+4)/4
class Block(nn.Module):
    def __init__(s,D,H): super().__init__(); s.H=H; s.q=nn.Linear(D,D); s.k=nn.Linear(D,D,bias=False); s.v=nn.Linear(D,D); s.o=nn.Linear(D,D); s.a=nn.LayerNorm(D); s.b=nn.LayerNorm(D); s.f1=nn.Linear(D,4*D); s.f2=nn.Linear(4*D,D)
    def forward(s,x,mask,drop=0.):
        B,T,D=x.shape; h=s.a(x); g=lambda l:l(h).view(B,T,s.H,D//s.H).transpose(1,2); y=F.scaled_dot_product_attention(g(s.q),g(s.k),g(s.v),attn_mask=mask).transpose(1,2).reshape(B,T,D)
        d=(lambda z:z*(torch.rand(B,1,D,device=z.device)>drop).to(z.dtype)/(1-drop)) if drop and s.training else (lambda z:z); x=x+d(s.o(y)); return x+d(s.f2(F.gelu(s.f1(s.b(x)))))
class Ear(nn.Module):
    def __init__(s,D=512,L=6,H=8,C=38,reach=0):
        super().__init__(); s.c1=nn.Conv1d(80,D,3,padding=1); s.c2=nn.Conv1d(D,D,3,stride=2,padding=1); s.blocks=nn.ModuleList(Block(D,H) for _ in range(L)); s.ln=nn.LayerNorm(D); s.head=nn.Linear(D,C); s.drop=0.
        p=torch.arange(1500)[:,None]*torch.exp(-math.log(10000)/(D//2-1)*torch.arange(D//2))[None]; s.register_buffer('pos',torch.cat([p.sin(),p.cos()],1),persistent=False)
    def forward(s,m,n=None):
        x=F.gelu(s.c2(F.gelu(s.c1(m)))).transpose(1,2); T=x.shape[1]; x=x+s.pos[:T]; mask=None if n is None else (torch.arange(T,device=x.device)[None]<n[:,None])[:,None,None,:]
        for b in s.blocks: x=b(x,mask,s.drop)
        return s.head(s.ln(x))
def whisper(path,layers=99):
    if path.endswith('ours.pt'): z=torch.load(path,map_location='cpu',weights_only=False); m=Ear(*z['shape']); m.load_state_dict({k:v.float() if v.is_floating_point() else v for k,v in z['ema'].items()}); return m
    if path.endswith('.safetensors'): from safetensors.torch import load_file; w=load_file(path)
    else: w=torch.load(path,map_location='cpu',weights_only=True)
    g=lambda n:w['model.encoder.'+n].float(); L=min(layers,1+max(int(a.split('.')[3]) for a in w if a.startswith('model.encoder.layers.'))); D=g('conv1.weight').shape[0]; m=Ear(D,L,D//64); sd=m.state_dict()
    for a,b in (('c1','conv1'),('c2','conv2'),('ln','layer_norm')): sd[a+'.weight']=g(b+'.weight'); sd[a+'.bias']=g(b+'.bias')
    for i in range(L):
        for a,b in (('q','self_attn.q_proj'),('k','self_attn.k_proj'),('v','self_attn.v_proj'),('o','self_attn.out_proj'),('a','self_attn_layer_norm'),('b','final_layer_norm'),('f1','fc1'),('f2','fc2')):
            for t in ('weight','bias'):
                if f'blocks.{i}.{a}.{t}' in sd: sd[f'blocks.{i}.{a}.{t}']=g(f'layers.{i}.{b}.{t}')
    nn.init.normal_(m.head.weight,std=.02); nn.init.zeros_(m.head.bias); sd['head.weight'],sd['head.bias']=m.head.weight.data,m.head.bias.data; m.load_state_dict(sd); return m
def exam():
    """ordinary readers it never heard, and reciters it never heard, cut up and mixed: [(sound, what the big network heard)]"""
    A=[]; X=np.memmap('ordinary.i16',np.int16,'r')
    for i in pickle.load(open('ordinary.pkl','rb')):
        if i.get('label') in ('correct','in_correct') and i['n']<20*SR: A.append((np.asarray(X[i['at']:i['at']+i['n']]),i['said']))
    A=A[:600]; B=[]; rng=np.random.default_rng(5)
    try: S=[Source('unknown')]; B=[(x,''.join(S3[k-1] for k in i)) for x,i in (sample(S,[1.],rng,6.,whole=0.,bend=0.) for _ in range(200))] if S[0].I else []
    except Exception as e: say('no unknown reciters:',e)
    X=np.memmap('phones.i16',np.int16,'r'); C=[(np.asarray(X[i['at']:i['at']+i['n']]),i['said']) for i in pickle.load(open('phones.pkl','rb')) if i.get('test') and i['n']<20*SR][:500]
    return A,B,C
@torch.no_grad()
def wrong(m,mel,items,dev):
    e=n=0; o=sorted(range(len(items)),key=lambda k:len(items[k][0]))
    for a in range(0,len(o),24):
        b=[items[k] for k in o[a:a+24]]; N=max(len(x) for x,_ in b); X=np.zeros((len(b),N),np.float32); [X.__setitem__((j,slice(0,len(x))),x.astype(np.float32)/(np.abs(x).max()+1.)*.5) for j,(x,_) in enumerate(b)]; L=torch.tensor([(len(x)//160+1)//2 for x,_ in b],device=dev)
        with torch.autocast('cuda' if dev!='cpu' else 'cpu',torch.float16 if dev!='cpu' else torch.bfloat16): l=m(mel(torch.from_numpy(X).to(dev)),L)
        for k,(x,s),t in zip(l.argmax(-1).cpu().numpy(),b,L.tolist()): k=k[:t]; h=''.join(S3[c-1] for c,p in zip(k,np.r_[-1,k[:-1]]) if c and c!=p); h,s=once(h.translate(fold)),once(s.translate(fold)); e+=dist(s,h); n+=len(s)
    return 100*e/max(1,n)
def teach(rank,name,init,layers,lr,total,until,q):
    try:
        dev=f'cuda:{rank}' if NG else 'cpu'; torch.manual_seed(rank)
        if NG: torch.cuda.set_device(rank); torch.backends.cuda.matmul.allow_tf32=True
        m=whisper(init,layers).to(dev); m.drop=.1; ema={k:v.detach().clone() for k,v in m.state_dict().items()}; test=Ear(m.c1.out_channels,len(m.blocks),m.blocks[0].H).to(dev).eval(); mel=Mel(dev); rooms=Rooms(dev); A,B,C=exam(); shape=(m.c1.out_channels,len(m.blocks),m.blocks[0].H)
        head=[p for n,p in m.named_parameters() if n.startswith('head')]; rest=[p for n,p in m.named_parameters() if not n.startswith('head')]; opt=torch.optim.AdamW([dict(params=rest,k=1.),dict(params=head,k=5.)],lr,weight_decay=.02,fused=bool(NG)); sc=torch.amp.GradScaler('cuda',enabled=bool(NG))
        parts=['ordinary','phones','learn','reciters','speech']; share=[.22,.38,.05,.22,.13]; k=[(p,h) for p,h in zip(parts,share) if os.path.exists(p+'.pkl') and len(pickle.load(open(p+'.pkl','rb')))]
        D=iter(torch.utils.data.DataLoader(Endless([p for p,_ in k],[h for _,h in k],total,100+rank),batch_size=None,num_workers=2 if NG else 1,prefetch_factor=6,pin_memory=bool(NG))); t0=time.time(); span=until-t0; step=0; tot=collections.deque(maxlen=200); secs=0; next_=t0+min(600,span*.1); best=1e9; say(name,sum(p.numel() for p in m.parameters())/1e6,'M; test',len(A),len(B),len(C),'; learns for',round(span/60),'min from',[p for p,_ in k])
        def save(tag,extra): torch.save(dict(ema={a:b.half() if b.is_floating_point() else b for a,b in ema.items()},shape=shape,reach=0,step=step,**extra),f'{OUT}/ear-{name}{tag}.pt')
        while (now:=time.time())<until:
            x,y,L=next(D); x=x.to(dev,non_blocking=True); y=y.to(dev,non_blocking=True); g=min(1.,(step+1)/400)*(.5*(1+math.cos(math.pi*(now-t0)/span))*.985+.015)
            for G in opt.param_groups: G['lr']=lr*g*G['k']
            with torch.no_grad():
                M=mel(rooms(x),bend=True); Bn,_,T=M.shape; av=M.mean((1,2),keepdim=True); fr=torch.arange(80,device=dev)[None,:,None]; ti=torch.arange(T,device=dev)[None,None]
                for _ in range(2): w=torch.randint(0,14,(Bn,1,1),device=dev); a=(torch.rand(Bn,1,1,device=dev)*(80-w)).long(); M=torch.where((fr>=a)&(fr<a+w)&(torch.rand(Bn,1,1,device=dev)<.4),av,M)
                w=torch.randint(0,14,(Bn,1,1),device=dev); a=(torch.rand(Bn,1,1,device=dev)*(T-w)).long(); M=torch.where((ti>=a)&(ti<a+w)&(torch.rand(Bn,1,1,device=dev)<.3),av,M)
            with torch.autocast('cuda' if NG else 'cpu',torch.float16 if NG else torch.bfloat16): o=m(M)
            lp=F.log_softmax(o.float(),-1).transpose(0,1); L=L.to(dev); loss=F.ctc_loss(lp,y,torch.full((Bn,),lp.shape[0],dtype=torch.long,device=dev),L,reduction='none',zero_infinity=True); loss=(loss/L.clamp(min=6)).mean()
            sc.scale(loss).backward(); sc.unscale_(opt); gn=torch.nn.utils.clip_grad_norm_(m.parameters(),1.); sc.step(opt); sc.update(); opt.zero_grad(set_to_none=True); step+=1; secs+=x.shape[0]*x.shape[1]/SR; d=min(.9995,step/(step+30))
            with torch.no_grad():
                P=[(v,w) for v,w in zip(ema.values(),m.state_dict().values())]; fl=[(v,w) for v,w in P if v.is_floating_point()]; torch._foreach_lerp_([v for v,_ in fl],[w for _,w in fl],1-d)
            if step%20==0: tot.append(float(loss))
            if step in (20,200) or step%2000==0: say(name,'step',step,'loss',round(float(np.mean(tot)),3),f'{secs/(time.time()-t0):.0f}x real time')
            if time.time()>next_:
                next_=time.time()+(60 if SMOKE else 1200); test.load_state_dict(ema); a,b,c=wrong(test,mel,A,dev),wrong(test,mel,B,dev) if B else 0.,wrong(test,mel,C,dev); say(name,'step',step,'loss',round(float(np.mean(tot)),3),f'| ordinary readers {a:.2f}% wrong, unknown reciters mixed {b:.2f}%, phones {c:.2f}%'); save('',dict(ordinary=a,mixed=b))
                if a+.5*b+.5*c<best: best=a+.5*b+.5*c; save('-best',dict(ordinary=a,mixed=b))
        test.load_state_dict(ema); a,b,c=wrong(test,mel,A,dev),wrong(test,mel,B,dev) if B else 0.,wrong(test,mel,C,dev); say(name,'END step',step,f'| ordinary readers {a:.2f}% wrong, unknown reciters mixed {b:.2f}%, phones {c:.2f}%'); save('',dict(ordinary=a,mixed=b))
    except Exception: say(name,'FAILED',traceback.format_exc()[-1500:])
    q.put(rank); os._exit(0)
def spawn(f,args):
    c=mp.get_context('spawn'); q=c.Queue(); P=[c.Process(target=f,args=(*a,q)) for a in args]; [p.start() for p in P]; [p.join() for p in P]
def main():
    say('GPUs',NG,[torch.cuda.get_device_name(i) for i in range(NG)],'cores',os.cpu_count(),'torch',torch.__version__,'smoke' if SMOKE else '',HOURS,'h')
    if NG>1: say('starts from',fetchours())
    names=[]
    for n,g,lim in (('ordinary',retasy(),None),('learn',(x for f in (errors,learners) for x in f()),.2 if SMOKE else None),('phones',phones(300 if SMOKE else None),None),('unknown',reciters(2 if SMOKE else 12,True),None),('reciters',reciters(3 if SMOKE else 100,False),.3 if SMOKE else 55),('speech',speech(.3 if SMOKE else 38),None)):
        if os.environ.get('ONLY') and n not in os.environ['ONLY'].split(','): continue
        try:
            if fetch(n,g,lim): names.append(n)
        except Exception: say(n,'FAILED',traceback.format_exc()[-900:])
    if len(names)<6 and not os.environ.get('ONLY'): say('STOPPED: only',names); sys.exit(1) # better no run than one without its best source
    of=max(1,NG); spawn(label,[(r,of,names) for r in range(of)]); say('labelled')
    REF=json.load(open(os.environ.get('REF') or fetchref())); REF={(a['s'],a['a']):a for a in REF['ayahs']}; keep(names,REF)
    until=T0+HOURS*3600-240; base=os.environ.get('BASE') or hub('tarteel-ai/whisper-base-ar-quran','pytorch_model.bin','model'); jobs=[(0,'base',base,99,3e-4,384. if NG else 48.,until)]
    if NG>1:
        try: jobs.append((1,'more',fetchours(),99,1.5e-4,384.,until))
        except Exception as e: say('STOPPED:',e); sys.exit(1)
    spawn(teach,jobs); say('DONE',[(os.path.basename(f),round(os.path.getsize(f)/1e6)) for f in glob.glob(OUT+'/*.pt')])
def fetchours():
    """the network in the app now, as its own training left it; checked, because another one must not take its place"""
    import hashlib,shutil
    for f in glob.glob('/kaggle/input/**/ear-base.pt',recursive=True):
        if hashlib.sha256(open(f,'rb').read()).hexdigest()=='4042c889517f0de9f55398718f2b143124dbdc66fe406686b9603bf8efa02ca8': return shutil.copy(f,TMP+'/ours.pt')
    raise RuntimeError('the network of the app is not beside this notebook')
def fetchref():
    import urllib.request; p=TMP+'/reference.json'; urllib.request.urlretrieve('https://raw.githubusercontent.com/elhittiabdel-25/Rafiqi/main/app/src/main/assets/engine/reference.json',p); return p
if __name__=='__main__': main()
