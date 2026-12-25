"""Every test line in three versions, all as a listener would get them: what the app plays now; the same clip with the touch
in the player; voiced again (polished, its own pauses), stored as 16 kbps Opus, with the touch in the player."""
import sys,json,os,numpy as np
sys.path.insert(0,"/home/claude/voice"); import finish,final,judge
from make import wav,dec,A
C=json.load(open("clips40.json")); R=sorted([json.loads(l) for f in ("ab0.txt","ab1.txt") for l in open(f)],key=lambda r:r["i"]); OLD={r["i"]:r["old"] for r in R}
os.makedirs("ver",exist_ok=True); os.makedirs("tmp",exist_ok=True)
# the old voice has a colour of its own: its curve comes from 20 old clips that are not in the test
old=[l for l in open(A+"old-kareem.txt").read().split() if l.endswith(".ogg")]; mine={f"audio/{c}/{k}.ogg" for c,k,_ in C}; rng=np.random.default_rng(3); pick=[f for f in rng.permutation(old) if f not in mine and "/quran/" not in f][:24]
co=finish.curve([dec(A+f.split("audio/",1)[1]) for f in pick],share=1.0); json.dump(co.tolist(),open("curve_old.json","w")); print("old voice, full correction:"," ".join(f"{int(f)}:{d:+.1f}" for f,d in zip(finish.HZ,co)))
cn=np.array(json.load(open("curve100.json")))
def touch(a,c,share=1.0,ratio=1.9):
    b=finish.level(finish.tone(a,finish.fir(np.asarray(c)*share)),ratio)
    for _ in range(2): b=final.limit(b*10**((-25-final.lufs(b))/20),10**(-10.5/20))
    return b
def even(a): return a*10**((-25-final.lufs(a))/20)
if __name__=="__main__":
    for i in range(40):
        now=final.rd(f"ab/{i:02d}-now.wav"); c=co if OLD[i] else cn; full=final.opus(even(final.rd(f"ab/{i:02d}-new.wav")),"tmp/x.ogg")
        for n,a in (("now",even(now)),("quick70",touch(now,c,.7)),("quick",touch(now,c)),("full70",touch(full,cn,.7)),("full",touch(full,cn))): wav(f"ver/{i:02d}-{n}.wav",a)
    print("done")
