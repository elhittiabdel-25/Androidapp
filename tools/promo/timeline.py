"""Best takes -> one voice track and timeline.tsv (line, start, end, when each word is said)."""
import json, os, re, subprocess, sys, wave
import numpy as np
R="/home/claude/androidapp/tools"; sys.path[:0]=[R+"/cards",R+"/tts","/home/claude/promo"]
from tracks import word_times
from lines import LINES
PICK=dict(hook=6,name=2,city1=2,city2=2,lamp=7,flag=2,round=0,back=0,voice=3,find=2,book=1,free=2,hadith=3,cta1=3,cta2=0,go=5)
SR=48000; TEMPO=1.0
def load(f):
    raw=subprocess.run(["ffmpeg","-v","error","-i",f,"-af",f"atempo={TEMPO},highpass=f=70","-ar",str(SR),"-ac","1","-f","f32le","-"],capture_output=True).stdout
    return np.frombuffer(raw,np.float32).copy()
def lufs(a):
    p=subprocess.run(["ffmpeg","-hide_banner","-f","f32le","-ar",str(SR),"-ac","1","-i","-","-af","ebur128","-f","null","-"],input=a.tobytes(),capture_output=True).stderr.decode()
    return float(re.findall(r"I:\s+(-?[\d.]+) LUFS",p)[-1])
t=0.30; track=[]; rows=[]
for id,text,gap in LINES:
    a=load(f"vo/{id}-{PICK[id]}.wav")
    n=SR//100; e=np.array([np.sqrt(np.mean(a[i:i+n]**2)) for i in range(0,len(a)-n,n)]); on=np.where(e>0.012*max(e)/0.25 if max(e)>0 else 1)[0]
    lo=max(0,on[0]-3)*n; hi=min(len(a),(on[-1]+6)*n); whole=a; pre=min(lo,8*n); a=a[lo:hi].copy()
    f=int(.01*SR); a[:f]*=np.linspace(0,1,f); a[-3*f:]*=np.linspace(1,0,3*f)
    gain=10**((-17.0-lufs(np.pad(a,(0,max(0,int(3.2*SR)-len(a))),mode="wrap")))/20); a*=gain
    # what is heard keeps its whole ending: the soft release of a last k or t comes after a short silence
    full=whole[lo-pre:].copy()*gain; full[:f]*=np.linspace(0,1,f); full[-3*f:]*=np.linspace(1,0,3*f)
    e=np.array([np.sqrt(np.mean(a[i:i+n]**2)) for i in range(0,len(a)-n,n)]); q=e<0.05*np.percentile(e,95); ps=[]; i=0
    while i<len(q):
        if q[i]:
            j=i
            while j<len(q) and q[j]: j+=1
            if j-i>=9: ps.append((i*10,j*10))
            i=j
        else: i+=1
    ms=len(a)*1000//SR; w=word_times(text,ms,ps)
    rows.append((id,t,t+len(a)/SR," ".join(f"{t+x/1000:.3f}" for _,x in w),len(w))); track.append((t-pre/SR,full)); t+=len(a)/SR+gap
out=np.zeros(int((t+1)*SR),np.float32)
for s,a in track: i=int(s*SR); out[i:i+len(a)]+=a
open("timeline.tsv","w").write("\n".join("\t".join([r[0],f"{r[1]:.3f}",f"{r[2]:.3f}",r[3]]) for r in rows)+f"\nend\t{t:.3f}\t{t:.3f}\t\n")
out.tofile("voice.f32"); 
for r in rows: print(f"{r[0]:7s} {r[1]:6.2f} {r[2]:6.2f}  {r[4]} words  {r[3]}")
print("total",round(t,2))
