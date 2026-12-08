#!/usr/bin/env bash
set -e
mkdir -p out
javac -d out src/main/java/hexaware/day13/*.java
for cls in Set1Main Set2Main Set3Main; do
  echo "===== $cls ====="
  java -cp out hexaware.day13.$cls
done
