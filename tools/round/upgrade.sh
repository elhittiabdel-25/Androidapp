#!/bin/bash
# Does a learner keep everything when an old version is updated to today's code? For each release tag given:
#   git fetch origin tag build-129 --no-tags && tools/round/upgrade.sh build-129 ...
# the old ProgressStore.kt saves a learner's progress, then today's code opens it.
set -e
HERE=$(cd "$(dirname "$0")" && pwd); ROOT=$(cd "$HERE/../.." && pwd); DATA=$ROOT/app/src/main/java/app/usulcards/data; W=$(mktemp -d); trap 'rm -rf $W' EXIT
LIB=$(ls -d /opt/gradle*/lib | tail -1); CP=$(ls $LIB/*.jar | grep -E "kotlin|annotations|trove|kotlinx-coroutines" | tr '\n' ':'); STD=$(ls $LIB/kotlin-stdlib-2*.jar | tail -1)
kc() { java -Xmx900m -cp "$CP" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -no-stdlib -no-reflect -nowarn -cp "$STD" "$@" 2>&1 | grep -v "Picked up\|^warning" || true; }
run() { java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 "$@" 2>&1 | grep -v "Picked up"; return ${PIPESTATUS[0]}; }
kc -d $W/new $HERE/FakeContext.kt $HERE/FakeJson.kt $HERE/FakeState.kt $DATA/Content.kt $DATA/Round.kt $DATA/Cities.kt $DATA/ProgressStore.kt $HERE/UpgradeAfter.kt
for t in "$@"; do
  echo "$t"
  git -C $ROOT show $t:app/src/main/java/app/usulcards/data/ProgressStore.kt > $W/Old.kt
  git -C $ROOT show $t:app/src/main/assets/content/cards.json | python3 -c 'import json,sys; [print(c["id"], c.get("path") or c.get("module"), sep="\t") for c in json.load(sys.stdin)["cards"]]' > $W/cards.tsv
  rm -f $W/data-*.kt; for f in Content Round Cities; do git -C $ROOT show $t:app/src/main/java/app/usulcards/data/$f.kt > $W/data-$f.kt 2>/dev/null || rm -f $W/data-$f.kt; done
  [ -f $W/data-Round.kt ] && DATAFILES="$HERE/FakeJson.kt $(ls $W/data-*.kt)" || DATAFILES=        # since 1.1.35 progress also holds the round and the map
  rm -rf $W/old; kc -d $W/old $HERE/FakeContext.kt $HERE/FakeState.kt $DATAFILES $W/Old.kt $HERE/UpgradeBefore.kt
  run -cp $W/old:$STD app.usulcards.UpgradeBeforeKt $W/cards.tsv $W/kept.bin
  (cd $ROOT/app/src/main/assets && run -cp $W/new:$STD app.usulcards.UpgradeAfterKt $W/kept.bin)
done
