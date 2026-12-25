import subprocess, numpy as np
W,H=135,240; p=subprocess.Popen(["ffmpeg","-v","error","-i","out.mp4","-vf",f"scale={W}:{H}:flags=area","-f","rawvideo","-pix_fmt","rgb24","-"],stdout=subprocess.PIPE)
F=np.frombuffer(p.stdout.read(),np.uint8).reshape(-1,H,W,3).astype(np.int16); n=len(F)
d1=np.array([np.abs(F[i+1]-F[i]).mean() for i in range(n-1)]); d2=np.array([np.abs(F[i+2]-F[i]).mean() for i in range(n-2)])
print("frames",n,"mean step",d1.mean().round(2))
g=[i+1 for i in range(n-2) if d1[i]>2.5 and d1[i+1]>2.5 and d2[i]<0.45*min(d1[i],d1[i+1])]; print("single-frame flashes:",[(k,round(k/30,2)) for k in g])
med=np.array([np.median(d1[max(0,i-6):i+7]) for i in range(n-1)]); j=[i for i in range(n-1) if d1[i]>4*med[i]+3]; print("jumps:",[(k,round(k/30,2),round(float(d1[k]),1)) for k in j])
s=d1<0.05; runs=[]; i=0
while i<n-1:
    if s[i]:
        k=i
        while k<n-1 and s[k]: k+=1
        if k-i>=6: runs.append((round(i/30,2),round(k/30,2)))
        i=k
    else: i+=1
print("still stretches:",runs)
print("joins:",[(k*96,round(float(d1[k*96-1]),2),round(float(med[k*96-1]),2)) for k in range(1,18)])
