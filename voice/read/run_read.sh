#!/bin/bash
# Re-Iman: reads all of Kareem's clips again on Kaggle's two GPUs (read_all.py). Input: the dataset reiman-read.
set -x
HERE=$(cd "$(dirname "$0")" && pwd); W=/kaggle/working; T=/tmp/read; mkdir -p $T/out $W; cp "$HERE"/*.py "$HERE"/*.xz "$HERE"/*.onnx $T/; cd $T
nvidia-smi -L; nproc; free -g | head -2; df -h /tmp | tail -1
xz -d jobs.json.xz
[ -n "$LIMIT" ] && [ "$LIMIT" != 0 ] && python3 -c "
import json; J=json.load(open('jobs.json')); s=max(1,len(J)//$LIMIT); json.dump(J[:2]+J[2::s],open('jobs.json','w'),ensure_ascii=False)"
pip install -q uv && uv venv -q -p 3.11 --seed venv || exit 1
. venv/bin/activate; unset UV_SYSTEM_PYTHON; PI="uv pip install -q --python $T/venv/bin/python"
$PI torch==2.6.0 --index-url https://download.pytorch.org/whl/cu124 || exit 1
$PI onnxruntime-gpu==1.22.0 onnx==1.17.0 numpy==1.26.4 scipy==1.14.1 numba==0.60.0 soundfile tiktoken "setuptools<80" wheel || exit 1
$PI --no-build-isolation openai-whisper==20240930 || exit 1
J=sherpa-onnx-omnilingual-asr-1600-languages-300M-ctc-2025-11-12
curl -sfL https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/$J.tar.bz2 | tar xj || exit 1
ls -la $J
curl -sfL https://github.com/k2-fsa/sherpa-onnx/releases/download/tts-models/vits-piper-ar_JO-kareem-medium.tar.bz2 | tar xj || exit 1      # the original Kareem, for the hard lines
python -c "import whisper; whisper.load_model('turbo', device='cpu')" || exit 1
python -c "import torch, onnxruntime as o; o.preload_dlls(); print('torch', torch.__version__, torch.cuda.device_count(), 'onnxruntime', o.__version__, o.get_available_providers())"
PART=${PART:-0/1}; GPUS=$(nvidia-smi -L | wc -l); H=$((GPUS * ${PER_GPU:-2})); N=$((H * ${PART#*/})); PID=      # PART 0/2: the first of two notebooks
for k in $(seq $((H * ${PART%/*})) $((H * ${PART%/*} + H - 1))); do
  GPU=$((k % GPUS)) TTS_THREADS=1 OMP_NUM_THREADS=1 HOURS=${HOURS:-9} python read_all.py $k/$N jobs.json out kareem-ft-e399.onnx $J vits-piper-ar_JO-kareem-medium/ar_JO-kareem-medium.onnx > read-$k.log 2>&1 & PID="$PID $!"
done
( while sleep 120; do nvidia-smi --query-gpu=utilization.gpu,memory.used --format=csv,noheader | tr '\n' ' '; tail -qn1 read-*.log; done ) & M=$!
wait $PID; kill $M
tail -n 25 read-*.log
cat out/read-*.jsonl > $W/read.jsonl; wc -l $W/read.jsonl
tar cf $W/ogg.tar -C out/ogg . ; tar cf - -C out/raw . | split -b 1500m - $W/raw.tar.; ls -la $W; echo DONE
