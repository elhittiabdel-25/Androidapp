#!/bin/bash
# test.sh [sample]: runs data/Round.kt and data/Cities.kt on this computer, over all the cards (about 20 s). "sample" also prints questions.
set -e
HERE=$(cd "$(dirname "$0")" && pwd); ROOT=$(cd "$HERE/../.." && pwd); DATA=$ROOT/app/src/main/java/app/usulcards/data
OUT=${ROUND_OUT:-/tmp/round}; L=$(ls -d /opt/gradle*/lib | tail -1); rm -rf $OUT; mkdir -p $OUT
KC=$(ls $L/kotlin-compiler-embeddable-*.jar $L/kotlin-stdlib-2*.jar $L/kotlin-reflect-*.jar $L/kotlin-script-runtime-*.jar $L/kotlin-daemon-embeddable-*.jar $L/annotations-*.jar $L/trove4j-*.jar $L/kotlinx-coroutines-core-jvm-*.jar | tr '\n' ':')
STD=$(ls $L/kotlin-stdlib-2*.jar | head -1)
java -Xmx2g -cp "$KC" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -no-reflect -no-stdlib -nowarn -cp $STD -d $OUT \
  $HERE/*.kt $DATA/Content.kt $DATA/Round.kt $DATA/ProgressStore.kt $DATA/Cities.kt $DATA/../ui/MapData.kt 2>&1 | grep -v '^Picked up' || true
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp $OUT:$STD app.usulcards.data.RoundTestKt $ROOT/app/src/main/assets/content/cards.json "$@" 2>&1 | grep -v '^Picked up'
