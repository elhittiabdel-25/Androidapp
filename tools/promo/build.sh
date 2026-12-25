#!/bin/bash
# build.sh: compiles src/*.kt over the scenes already compiled in /tmp/scenes/all
L=$(ls -d /opt/gradle*/lib | tail -1); O=/tmp/scenes; P=/home/claude/promo
KC=$(ls $L/kotlin-compiler-embeddable-*.jar $L/kotlin-stdlib-2*.jar $L/kotlin-reflect-*.jar $L/kotlin-script-runtime-*.jar $L/kotlin-daemon-embeddable-*.jar $L/annotations-*.jar $L/trove4j-*.jar $L/kotlinx-coroutines-core-jvm-*.jar | tr '\n' ':')
STD=$(ls $L/kotlin-stdlib-2*.jar | head -1)
java -Xmx3g -Xss16m -cp "$KC" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -no-reflect -no-stdlib -nowarn -module-name scenes -cp $STD:$O/new:$O/all -Xfriend-paths=$O/new,$O/all -d $P/cls $P/src/*.kt 2>&1 | grep -vE "JAVA_TOOL_OPTIONS|_JAVA_OPTIONS"
true
