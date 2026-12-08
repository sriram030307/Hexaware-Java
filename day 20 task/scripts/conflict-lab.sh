#!/usr/bin/env bash
# Run from a prepared scenario repo to demonstrate a same-line merge conflict.
set -euo pipefail
git switch main
git switch -c conflict/branch-a
echo "shared-line-from-A" > conflict-demo.txt
git add conflict-demo.txt && git commit -m "test: branch A change"
git switch main
git switch -c conflict/branch-b
echo "shared-line-from-B" > conflict-demo.txt
git add conflict-demo.txt && git commit -m "test: branch B change"
git switch conflict/branch-a
if git merge conflict/branch-b; then
  echo "No conflict was produced; edit the same tracked file on both branches first."
else
  echo "Resolve conflict markers in conflict-demo.txt, then git add conflict-demo.txt && git commit."
fi
