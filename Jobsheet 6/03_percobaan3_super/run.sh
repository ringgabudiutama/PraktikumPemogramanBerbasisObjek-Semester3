#!/bin/sh
cd "$(dirname "$0")"
mkdir -p out && javac -d out *.java && java -cp out Percobaan3
