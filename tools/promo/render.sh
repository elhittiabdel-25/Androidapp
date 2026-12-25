#!/bin/bash
# render.sh FROM TO NAME: one segment, frames FROM..TO-1
cd /home/claude/promo
./run.sh Promo film $1 $2 2>seg/$3.log | ffmpeg -y -v error -f rawvideo -pix_fmt rgb24 -s 1080x1920 -r 30 -i - -vf "scale=out_color_matrix=bt709:out_range=tv,format=yuv420p" -c:v libx264 -preset medium -crf 17.5 -x264-params aq-mode=3:keyint=60 -colorspace bt709 -color_primaries bt709 -color_trc bt709 -threads 1 seg/$3.part.mp4 && mv seg/$3.part.mp4 seg/$3.mp4 && echo "$3 $1-$2 done $(date +%T)" >> seg/done.txt
