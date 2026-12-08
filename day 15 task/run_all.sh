#!/usr/bin/env bash
set -e
mkdir -p out
javac -d out src/main/java/hexaware/day15/*.java
for cls in Set1Main Set2Main Set3Main; do
  echo "===== $cls ====="
  java -cp out hexaware.day15.$cls
done
