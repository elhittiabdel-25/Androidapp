"""Chooses recordings of tarteel-ai/tlog (Tarteel AI, CC BY 4.0) from all over the Quran: two groups of rows of each of its files, at most
70 recordings an ayah. python phones.py <folder>: phones-*.parquet there, 16 kHz FLAC with surah, ayah and whether it is kept for the test."""
import os,sys,io,re,random,collections,time
from concurrent.futures import ThreadPoolExecutor
import numpy as np,pyarrow as pa,pyarrow.parquet as pq,soundfile as sf,soxr
from huggingface_hub import HfApi,HfFileSystem
T=os.environ['HF_TOKEN'].strip(); R='tarteel-ai/tlog'; SMOKE=os.environ.get('SMOKE')=='1'; D=sys.argv[1]; os.makedirs(D,exist_ok=True); fs=HfFileSystem(token=T); t0=time.time()
F=sorted(f for f in HfApi(token=T).list_repo_files(R,repo_type='dataset') if re.match(r'data/clean-.*\.parquet',f)); random.Random(1).shuffle(F); F=F[:6] if SMOKE else F
def convert(r):
    m=re.match(r'(\d+)_(\d+)_(\w+)',os.path.basename(r['audio']['path'] or ''))
    try: x,sr=sf.read(io.BytesIO(r['audio']['bytes']),dtype='float32',always_2d=True)
    except Exception: return None
    x=x.mean(1)
    if not m or not 1.<len(x)/sr<30 or np.abs(x).max()<.004: return None
    b=io.BytesIO(); sf.write(b,(np.clip(soxr.resample(x,sr,16000),-1,1)*32767).astype(np.int16),16000,format='FLAC'); return dict(id='_'.join(m.groups()),s=int(m[1]),a=int(m[2]),flac=b.getvalue()),len(x)/sr
def read(f):
    for k in range(4):
        try:
            g=pq.ParquetFile(fs.open(f'datasets/{R}/{f}')); rnd=random.Random(f); L=[]
            for i in rnd.sample(range(g.num_row_groups),min(2,g.num_row_groups)):
                rows=g.read_row_group(i,columns=['audio']).to_pylist(); L+=[y for y in map(convert,rnd.sample(rows,min(len(rows),60))) if y]
            return L
        except Exception as e: err=type(e).__name__; time.sleep(5*(k+1))
    print('RESULT not read',f,err,flush=True); return []
seen=collections.Counter(); ids=set(); buf=[]; n=k=0; sec=0.
def flush():
    global buf,k
    pq.write_table(pa.Table.from_pylist(buf),f'{D}/phones-{k:03d}.parquet',compression='none'); k+=1; buf=[]
with ThreadPoolExecutor(4) as ex:
    for j,L in enumerate(ex.map(read,F)):
        for r,d in L:
            q=(r['s'],r['a'])
            if seen[q]>=70 or r['id'] in ids: continue
            seen[q]+=1; ids.add(r['id']); r['test']=j%40==0; buf.append(r); n+=1; sec+=d
        if len(buf)>=4000: flush()
        if j%60==0: print('RESULT files',j+1,'recordings',n,'hours',round(sec/3600,1),'ayahs',len(seen),'minutes',round((time.time()-t0)/60),flush=True)
if buf: flush()
print('RESULT END recordings',n,'hours',round(sec/3600,1),'ayahs',len(seen),'surahs',len({s for s,_ in seen}),'MB',round(sum(os.path.getsize(f'{D}/{f}') for f in os.listdir(D))/1e6),'minutes',round((time.time()-t0)/60)); assert n>(100 if SMOKE else 15000)
