#!/bin/bash
cd "$(dirname "$0")"
mkdir -p out
find src -name "*.java" > sources.txt
javac -encoding UTF-8 --release 17 -cp "lib/junit-platform-console-standalone-1.10.2.jar" -d out @sources.txt
java -jar lib/junit-platform-console-standalone-1.10.2.jar execute -cp out --scan-classpath --details=tree --disable-banner
