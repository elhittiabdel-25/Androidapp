#!/bin/bash
# build.sh [ArtWaveNN.kt ...]: with no file, compiles every scene (once a session); with files, only those (about 15 s).
set -e
HERE=$(cd "$(dirname "$0")" && pwd); ROOT=$(cd "$HERE/../../.." && pwd); UI=$ROOT/app/src/main/java/app/usulcards/ui
OUT=${SCENE_OUT:-/tmp/scenes}; L=$(ls -d /opt/gradle*/lib | tail -1); mkdir -p $OUT/src
KC=$(ls $L/kotlin-compiler-embeddable-*.jar $L/kotlin-stdlib-2*.jar $L/kotlin-reflect-*.jar $L/kotlin-script-runtime-*.jar $L/kotlin-daemon-embeddable-*.jar $L/annotations-*.jar $L/trove4j-*.jar $L/kotlinx-coroutines-core-jvm-*.jar | tr '\n' ':')
STD=$(ls $L/kotlin-stdlib-2*.jar | head -1)
k() { java -Xmx3g -Xss16m -cp "$KC" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -no-reflect -no-stdlib -nowarn -module-name scenes "$@" 2>&1 | grep -v "JAVA_TOOL_OPTIONS" || true; }
if [ $# = 0 ]; then
  rm -rf $OUT/all $OUT/new $OUT/src/*; python3 $HERE/strip.py $UI $OUT/src
  k -cp $STD -d $OUT/all $HERE/*.kt $OUT/src/*.kt
else
  # recompiled files go first on the class path, over the full build
  k -cp $STD:$OUT/all -Xfriend-paths=$OUT/all -d $OUT/new "$@"
fi
