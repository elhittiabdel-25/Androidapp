"""The whole recipe on a finished clip: tone, ends, gentle peak limit, the app's own Opus file; loudness like the app's clips."""
import sys,json,subprocess,os,re,wave,numpy as np
sys.path.insert(0,"/home/claude/voice"); import finish
from scipy.ndimage import maximum_filter1d, uniform_filter1d
SR=22050; H=finish.fir(np.array(json.load(open("/home/claude/voice/curve100.json"))))
def lufs(a):
    o=subprocess.run(["ffmpeg","-hide_banner","-f","f32le","-ar",str(SR),"-ac","1","-i","-","-af","apad=pad_dur=1,ebur128","-f","null","-"],input=a.astype(np.float32).tobytes(),capture_output=True).stderr.decode(); return float(re.findall(r"I:\s+(-?[\d.]+) LUFS",o)[-1])
def limit(a,top):
    n=int(.004*SR)|1; p=maximum_filter1d(np.abs(a),2*n+1); g=np.minimum(1,top/np.maximum(p,1e-9)); return a*uniform_filter1d(g,n)
def finished(a,target=-25.0,top=-10.5):
    b=finish.level(finish.tone(a,H)); 
    for _ in range(2): b=limit(b*10**((target-lufs(b))/20),10**(top/20))
    return b
def opus(a,f):
    subprocess.run(["ffmpeg","-y","-v","error","-f","f32le","-ar",str(SR),"-ac","1","-i","-","-c:a","libopus","-b:a","16k","-ac","1",f],input=a.astype(np.float32).tobytes(),check=True); return np.frombuffer(subprocess.run(["ffmpeg","-v","error","-i",f,"-ar",str(SR),"-ac","1","-f","f32le","-"],capture_output=True).stdout,np.float32).copy()
def rd(f):
    w=wave.open(f); return np.frombuffer(w.readframes(w.getnframes()),np.int16)/32768
