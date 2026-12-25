import sys, os, json, re, wave
R="/home/claude/androidapp/tools/tts"; sys.path.insert(0,R); sys.path.insert(0,"/home/claude/promo")
from kareem import speak, write_wav
from roundtrip import wer
from build_content import letters
from speech_check import transcribe
from lines import LINES
N=int(sys.argv[1]); only=set(sys.argv[2].split(",")) if len(sys.argv)>2 else None; first=int(sys.argv[3]) if len(sys.argv)>3 else 0
T="/home/claude/tts-tools"; jobs=[]
for id,text,_ in LINES:
    if only and id not in only: continue
    for k in range(first, first+N):
        f=f"vo/{id}-{k}.wav"; speak(text,f,length=0.90); jobs.append((id,k,f,text))
heard=transcribe(T,[j[2] for j in jobs],2)
rows=json.load(open("vo/scores.json")) if os.path.exists("vo/scores.json") else {}
for id,k,f,text in jobs:
    w=wave.open(f); d=w.getnframes()/w.getframerate(); h=heard.get(f,"")
    rows[f"{id}-{k}"]=[round(wer(letters(text),letters(h)),2),round(d,2),h]
json.dump(rows,open("vo/scores.json","w"),ensure_ascii=False,indent=0)
for id,text,_ in LINES:
    if only and id not in only: continue
    best=sorted([(v[0],v[1],k,v[2]) for k,v in rows.items() if k.rsplit("-",1)[0]==id])
    print(id, " | ".join(f"{b[2].rsplit('-',1)[1]}:{b[0]} {b[1]}s" for b in best[:6])); print("    ",best[0][3])
