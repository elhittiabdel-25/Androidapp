#!/bin/bash
# Pictures of the map and its cities in seconds, without Android (run tools/scenes/local/build.sh once a session first):
#   render.sh OUT.png PX [night]                      the whole map, PX pixels a map unit
#   render.sh cities OUT.png PX [GLOW]                the seventeen cities side by side
#   render.sh scenes OUT.png hadith,quran,... [night] pages of cities
set -e
HERE=$(cd "$(dirname "$0")" && pwd); ROOT=$(cd "$HERE/../.." && pwd); U=$ROOT/app/src/main/java/app/usulcards/ui
bash $HERE/../scenes/local/build.sh $U/MapArt.kt $U/MapData.kt $U/CityArt.kt $HERE/MapRender.kt
STD=$(ls /opt/gradle*/lib/kotlin-stdlib-2*.jar | tail -1); O=${SCENE_OUT:-/tmp/scenes}
cd $ROOT; java -Djava.awt.headless=true -cp $O/new:$O/all:$STD app.usulcards.ui.MapRenderKt "$@" 2>&1 | grep -v "Picked up"
