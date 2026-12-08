#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
for repo in payments-service healthcare-reporting retail-pricing; do
  cd "$ROOT/$repo"
  git init -b main
  git config user.name "Training Developer"
  git config user.email "training@example.com"
  git add .gitignore README.md
  git commit -m "chore: initialize repository"
  git add src
  git commit -m "feat: add starter application"
  git switch -c "feature/lab-work"
  echo "# Lab notes" >> README.md
  git add README.md
  git commit -m "docs: add lab notes"
  git switch main
done
echo "Three local Git repositories initialized. Add your own remote with git remote add origin <URL>."
