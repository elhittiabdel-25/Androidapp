import sys,json,os,wave,numpy as np
W_,N_=map(int,sys.argv[1].split("/")); part=sys.argv[2]; sys.argv=["x","0","0"]
src=open("/home/claude/voice/phone.py").read().split("v=lab.Voice(); X=")[0]; exec(src)
sys.path[:0]=["/home/claude/androidapp/tools/tts"]
from speech_check import transcribe; from roundtrip import wer; from build_content import letters
from speechmos import dnsmos; from scipy.signal import resample_poly
os.makedirs("w16b",exist_ok=True); V=["now","quick70","quick","full70","full"]; ids=[i for i in range(40) if i%N_==W_]
def judge_(i,a):
    s,h=judge.score(a,C[i][2]); t=[judge.FOLD[x] for x in judge.target(C[i][2])[1] if x in judge.FOLD]; return s,bench.edit(t,[judge.FOLD[x] for x in h if x in judge.FOLD])/len(t)
out={}
if part=="a":
    for i in ids:
        for n in V:
            a=rd(f"ver/{i:02d}-{n}.wav"); s,l=judge_(i,a); s2,l2=judge_(i,outside(a,i,2.)); x=resample_poly(a.astype(np.float64),320,441); m=dnsmos.run((x/np.abs(x).max()*.7).astype(np.float32),sr=16000); out[f"{i}/{n}"]=dict(quiet=[s,l],noisy=[s2,l2],mos=[float(m["sig_mos"]),float(m["ovrl_mos"]),float(m["p808_mos"])])
else:
    for S in (99.,10.,4.):
        for n in ("now","quick70","full70"):
            fs=[]
            for i in ids:
                a=rd(f"ver/{i:02d}-{n}.wav"); a=outside(a,i,S) if S<50 else a*10**(5/20); x=resample_poly(np.r_[np.zeros(4000),a,np.zeros(9000)],320,441); f=f"w16b/{n}-{int(S)}-{i:02d}.wav"; w=wave.open(f,"wb"); w.setnchannels(1); w.setsampwidth(2); w.setframerate(16000); w.writeframes((np.clip(x*1.5,-1,1)*32767).astype("<i2").tobytes()); w.close(); fs.append(f)
            h={}
            for j in range(0,len(fs),10): h.update(transcribe("/home/claude/tts-tools",fs[j:j+10],1))
            for i,f in zip(ids,fs): out[f"{i}/{n}/{int(S)}"]=[wer(letters(C[i][2]),letters(h.get(f,""))),h.get(f,"")]
json.dump(out,open(f"meas-{part}{W_}.json","w"),ensure_ascii=False); print(part,W_,"done")
