import sys,json,wave,subprocess,re,numpy as np,random
sys.path.insert(0,"/home/claude/voice"); import judge,finish,bench,lab
from scipy.signal import butter,sosfilt
from make import wav
def rd(f):
    w=wave.open(f); return np.frombuffer(w.readframes(w.getnframes()),np.int16)/32768
def lufs(a):
    o=subprocess.run(["ffmpeg","-hide_banner","-f","f32le","-ar","22050","-ac","1","-i","-","-af","apad=pad_dur=1,ebur128","-f","null","-"],input=a.astype(np.float32).tobytes(),capture_output=True).stderr.decode(); return float(re.findall(r"I:\s+(-?[\d.]+) LUFS",o)[-1])
hp=butter(2,420,"high",fs=22050,output="sos"); lp=butter(2,9000,"low",fs=22050,output="sos")
def pink(n,rng):
    s=np.fft.rfft(rng.standard_normal(n)); f=np.maximum(np.fft.rfftfreq(n,1/22050),60); y=np.fft.irfft(s/f**.6,n); return y/np.std(y)
def outside(a,i,snr):
    a=a*10**((-20-lufs(a))/20); a=sosfilt(lp,sosfilt(hp,a)); rng=np.random.default_rng(900+i); return a+pink(len(a),rng)*10**((-20-snr)/20)
R=sorted([json.loads(l) for f in ("ab0.txt","ab1.txt") for l in open(f)],key=lambda r:r["i"]); C=json.load(open("clips40.json"))
v=lab.Voice(); X=[json.loads(l)["text"] for l in open("data/metadata.jsonl",encoding="utf-8")][:20]; D=finish.curve([v.say(x,seed=i,raw=True,noise=.5) for i,x in enumerate(X)]); json.dump(D.tolist(),open("curve.json","w")); H=finish.fir(D); print("correction dB:"," ".join(f"{int(f)}:{d:+.1f}" for f,d in zip(finish.HZ,D)))
W={"now":lambda i:rd(f"ab/{i:02d}-now.wav"),"polished":lambda i:rd(f"ab/{i:02d}-new.wav"),"+tone":lambda i:finish.tone(rd(f"ab/{i:02d}-new.wav"),H),"+ends":lambda i:finish.level(rd(f"ab/{i:02d}-new.wav")),"+tone+ends":lambda i:finish.level(finish.tone(rd(f"ab/{i:02d}-new.wav"),H))}
S=float(sys.argv[1]); idx=[r["i"] for r in R][:int(sys.argv[2])]; old={r["i"]:r["old"] for r in R}
for n,f in W.items():
    d=[];c=[]
    for i in idx:
        s,h=judge.score(outside(f(i),i,S),C[i][2]); t=[judge.FOLD[x] for x in judge.target(C[i][2])[1] if x in judge.FOLD]; d.append(s); c.append(bench.edit(t,[judge.FOLD[x] for x in h if x in judge.FOLD])/len(t))
    d=np.array(d); c=np.array(c); o=np.array([old[i] for i in idx]); print(f"{n:12s} noise {S:+.0f} dB: doubt {d.mean():.3f}  letters misheard {c.mean()*100:.1f}%   (new-voice {c[~o].mean()*100:.1f}%, old-voice {c[o].mean()*100:.1f}%)",flush=True)
