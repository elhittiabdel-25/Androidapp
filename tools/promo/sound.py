"""Kareem's voice over a quiet natural bed: wind that follows the flight, sea, night, morning birds, small real-world sounds. No music."""
import numpy as np, subprocess, re
from scipy.signal import butter, sosfilt, fftconvolve
SR=48000; rng=np.random.default_rng(4)
T={}; W={}
for l in open("timeline.tsv"):
    f=l.rstrip("\n").split("\t"); T[f[0]]=(float(f[1]),float(f[2])); W[f[0]]=[float(x) for x in (f[3].split() if len(f)>3 else [])]
END=T["end"][0]; N=int(END*SR); t=np.arange(N)/SR
def bp(x,lo,hi,o=2): return sosfilt(butter(o,[lo,hi],"band",fs=SR,output="sos"),x)
def lp(x,f,o=2): return sosfilt(butter(o,f,"low",fs=SR,output="sos"),x)
def hp(x,f,o=2): return sosfilt(butter(o,f,"high",fs=SR,output="sos"),x)
def pink(n):
    s=np.fft.rfft(rng.standard_normal(n)); f=np.maximum(np.arange(len(s)),1); y=np.fft.irfft(s/np.sqrt(f),n); return y/np.std(y)
def env(pts): x,y=zip(*pts); return np.interp(t,x,y)
L=np.zeros(N); R=np.zeros(N)
def add(x,at,g,pan=0.):
    i=int(at*SR)
    if i<0: x=x[-i:]; i=0
    n=min(len(x),N-i)
    if n>0: L[i:i+n]+=x[:n]*g*np.sqrt((1-pan)/2)*1.414; R[i:i+n]+=x[:n]*g*np.sqrt((1+pan)/2)*1.414
# --- the air of the flight: louder and brighter as the land runs by
sp=np.array([[float(v) for v in l.split()] for l in open("speed.txt")]); v=np.interp(t,sp[:,0],np.minimum(sp[:,1],70)/70); v=lp(v,3.0,1); v=np.clip(v,0,1)
day=env([(0,1),(T["round"][0]-.2,1),(T["round"][0]+.6,.35),(T["free"][0],.35),(T["free"][0]+.6,.8),(END,.9)])
for ch in (0,1):
    a=bp(pink(N),90,520); b=bp(pink(N),350,1500); c=bp(pink(N),900,4200)
    slow=.75+.25*np.sin(2*np.pi*t*.13+ch*1.3)*np.sin(2*np.pi*t*.071)
    x=.018*day*slow*a+v**1.1*(.036*a+.044*b)+v**2.2*.026*c
    (L if ch==0 else R)[:]+=x
# --- sea at the start and at the coasts
sea=bp(pink(N),200,2600)*(.5+.5*np.sin(2*np.pi*t/3.1-1.2))**2
g=env([(0,1),(2.2,.9),(3.2,0),(c0:=T["lamp"][0]-.2,0),(c0+.8,.55),(T["round"][0],.4),(T["round"][0]+.6,0),(END,0)]); L+=sea*g*.013; R+=np.roll(sea,900)*g*.013
# --- crickets of the night, far away
nt=env([(0,0),(T["round"][0],0),(T["round"][0]+1.2,1),(T["free"][0]+.5,1),(T["free"][1]+.6,0),(END,0)])
for f0,rate,ph,pan in ((4150,2.3,0.,-.5),(4620,1.9,.4,.6)):
    k=(t*rate+ph)%1; gate=((k<.34)&((t*rate*0+t*31)%1<.55)).astype(float); gate=lp(gate,260,1); x=np.sin(2*np.pi*f0*t)*gate*nt*.0052; L+=x*(1-pan)/1.4; R+=x*(1+pan)/1.4
# --- birds of the morning
def bird(kind):
    n=int(SR*(.10+.06*rng.random())); u=np.linspace(0,1,n); f=(2700+900*rng.random())*(1+(.22 if kind else -.18)*np.sin(np.pi*u*1.4)); p=2*np.pi*np.cumsum(f)/SR; return np.sin(p)*np.sin(np.pi*u)**1.6
h=T["hadith"][0]
for base,n in ((h+.9,3),(h+3.4,4),(h+6.4,3),(T["cta1"][0]+1.9,4),(T["cta2"][0]+1.4,3),(T["go"][1]+.2,4)):
    pan=rng.uniform(-.7,.7); at=base
    for k in range(n): add(bird(k%2),at,.020*rng.uniform(.6,1),pan); at+=rng.uniform(.13,.24)
for base in (0.35,1.3): add(bird(0),base,.012,.5); add(bird(1),base+.17,.010,.5)
# --- small sounds
def puff(d=.22,lo=250,hi=2400): n=int(d*SR); u=np.arange(n)/SR; return bp(rng.standard_normal(n),lo,hi)*np.exp(-u/(d*.28))*np.minimum(1,u/.004)
def tick(f=1500,d=.030): n=int(d*4*SR); u=np.arange(n)/SR; return (np.sin(2*np.pi*f*u)*np.exp(-u/(d*.30))*.6+bp(rng.standard_normal(n),1200,5200)*np.exp(-u/.004)*.5)*np.minimum(1,u/.0008)
def thump(f=95,d=.16): n=int(d*3*SR); u=np.arange(n)/SR; return np.sin(2*np.pi*(f*u+18*(1-np.exp(-u/.02))/50))*np.exp(-u/(d*.45))*np.minimum(1,u/.003)
def swish(d=.55,lo=300,hi=3200,peak=.45): n=int(d*SR); u=np.linspace(0,1,n); e=np.where(u<peak,(u/peak)**2,((1-u)/(1-peak))**1.6); return bp(rng.standard_normal(n),lo,hi)*e
la,fl,ro,ba,vo,fi,bo,fr=[(T[k],W[k]) for k in ("lamp","flag","round","back","voice","find","book","free")]
add(swish(.7),T["hook"][1]+.05,.11); add(thump(80),T["hook"][1]+.72,.16)                       # the world enters the phone
add(swish(.7),T["name"][1]-.05,.10)
for k in ("city2",):
    for i in (0,3,6): add(tick(900,.05),W[k][i]-.03,.09); add(thump(140,.08),W[k][i]-.03,.07)
s0,s1=la[1][2],la[0][1]+.1                                                                     # fourteen lamps catch
for i in range(14):
    a=np.interp((i+.98)/14,[0,1],[0,1]); u=np.linspace(0,1,400); rr=u*u*(3-2*u); at=s0+(s1-s0)*np.interp(a,rr,u); add(puff(.16,260,1500),at,.050,.5-i/14); add(tick(2100,.010),at,.016,.5-i/14)
m=int(1.9*SR); u=np.arange(m)/SR; cloth=lp(rng.standard_normal(m),1500)*(.35+.65*np.abs(np.sin(2*np.pi*(5.2*u+.35*np.sin(2*np.pi*1.1*u)))))**2*np.interp(u,[0,.12,.9,1.9],[0,1,.55,0])
add(thump(110,.12),fl[0][0]+.02,.09); add(cloth[:int(.5*SR)]*np.linspace(1,0,int(.5*SR)),fl[1][2]-.05,.040,.2); add(cloth,fl[0][1]+.05,.075,.2)                            # the mast, then the cloth
add(swish(.6),ro[0][0]-.10,.10)                                                                # the phone comes
def tap(at,g=.13): add(tick(1250,.020),at,g); add(thump(160,.05),at,g*.6)
a,_=ro; tap(a[0]+.72); add(swish(.30,500,4000),a[0]+.80,.05); tap(a[0]+1.34); add(puff(.26),a[0]+1.44,.11); add(swish(.30,500,4000),a[0]+1.90,.05)
for d in (2.18,2.32,2.46): tap(a[0]+d,.085)
add(puff(.26),a[0]+2.62,.11)
b=ba[0][0]; add(swish(.30,500,4000),b,.05); tap(b+.58); add(thump(84,.22),b+.68,.20); add(swish(.5,300,2200),b+.74,.05); add(swish(.4,400,3500),ba[1][5]-.05,.022)
add(swish(.30,500,4000),vo[0][0]-.12,.05); add(swish(.6,250,2400),vo[0][0]+.16,.07)
f=fi[0][0]; add(swish(.30,500,4000),f-.14,.05)
for d in (.42,.62,.92,1.10,1.28): add(tick(1700,.014),f+d,.085)
for i in range(22): add(tick(2600,.007),fi[1][3]-.1+1.05*(i/22)**1.7,.022)
c=bo[0][0]; add(swish(.30,500,4000),c-.16,.05); tap(c+.84); add(swish(.4,400,3500),c+.92,.05); add(swish(.5,200,1800),bo[1][2]-.05,.08); add(thump(88,.2),bo[1][2]+.40,.17)
add(swish(.55),T["free"][0]-.28,.09)
for i in (1,2,4): add(tick(1000,.04),fr[1][i]-.06,.10); add(thump(150,.07),fr[1][i]-.06,.09)
hw=W["hadith"]; m=int((hw[18]+1.1-hw[12])*SR); u=np.linspace(0,1,m); add(bp(pink(m),500,5200)*u**2*np.minimum(1,(1-u)/.16)*.9,hw[12],.030)      # the light grows
for k,i in (("cta1",4),("cta2",3)): add(tick(1000,.04),W[k][i]-.06,.10); add(thump(150,.07),W[k][i]-.06,.10)
add(cloth[:int(1.5*SR)],T["cta1"][0]-.1,.05,-.4); add(cloth[:int(1.5*SR)],T["go"][0]-.2,.04,.4)
bed=np.stack([L,R],1); fade=np.interp(t,[0,.15,END-.9,END],[0,1,1,0]); bed*=fade[:,None]
# --- the voice: a little firmer and clearer, always in front
raw=np.fromfile("voice.f32",np.float32)[:N]; raw=np.pad(raw,(0,N-len(raw)))
p=subprocess.run(["ffmpeg","-v","error","-f","f32le","-ar",str(SR),"-ac","1","-i","-","-af","highpass=f=78,equalizer=f=240:t=q:w=1.1:g=-1.5,equalizer=f=3300:t=q:w=1.0:g=2.2,acompressor=threshold=-22dB:ratio=2.4:attack=6:release=140:makeup=1.6","-f","f32le","-"],input=raw.astype(np.float32).tobytes(),capture_output=True); vox=np.frombuffer(p.stdout,np.float32)[:N].astype(float)
n=int(.11*SR); ir=np.zeros((n,2)); u=np.arange(n)/SR                                              # a breath of a room, no echo
for ch in (0,1): ir[:,ch]=rng.standard_normal(n)*np.exp(-u/.028)*np.minimum(1,u/.006)
ir/=np.sqrt((ir**2).sum(0)); room=np.stack([hp(fftconvolve(vox,ir[:,ch])[:N],300) for ch in (0,1)],1)*.055
from scipy.ndimage import maximum_filter1d
e=lp(maximum_filter1d(lp(np.abs(vox),12,1),int(.34*SR)),8,1); duck=1-.62*np.clip(e/.04,0,1)
mix=vox[:,None]+room+bed*duck[:,None]*1.0
mix.astype(np.float32).tofile("mix.f32"); bed.astype(np.float32).tofile("bed.f32")
def lufs(x):
    q=subprocess.run(["ffmpeg","-hide_banner","-f","f32le","-ar",str(SR),"-ac",str(x.shape[1]),"-i","-","-af","ebur128=peak=true","-f","null","-"],input=x.astype(np.float32).tobytes(),capture_output=True).stderr.decode()
    return float(re.findall(r"I:\s+(-?[\d.]+) LUFS",q)[-1]), float(re.findall(r"Peak:\s+(-?[\d.]+) dBFS",q)[-1])
print("voice",lufs(np.stack([vox,vox],1)),"bed",lufs(bed),"mix",lufs(mix))
g=-14.5-lufs(mix)[0]
subprocess.run(["ffmpeg","-y","-v","error","-f","f32le","-ar",str(SR),"-ac","2","-i","mix.f32","-af",f"volume={g:.2f}dB,alimiter=limit=0.84:attack=4:release=60:level=false","-ar","48000","sound.wav"],check=True)
q=subprocess.run(["ffmpeg","-hide_banner","-i","sound.wav","-af","ebur128=peak=true","-f","null","-"],capture_output=True).stderr.decode(); print("final",re.findall(r"I:\s+(-?[\d.]+) LUFS",q)[-1],"LUFS peak",re.findall(r"Peak:\s+(-?[\d.]+) dBFS",q)[-1],"length",N/SR)
