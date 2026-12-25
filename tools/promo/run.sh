#!/bin/bash
# run.sh Class args...
STD=$(ls /opt/gradle*/lib/kotlin-stdlib-2*.jar | head -1); O=/tmp/scenes; P=/home/claude/promo
exec java -Xmx2600m -XX:+UseParallelGC -Djava.awt.headless=true -cp $P/cls:$O/new:$O/all:$STD app.usulcards.ui."$@" 2> >(grep -vE "JAVA_TOOL_OPTIONS|_JAVA_OPTIONS" >&2)
