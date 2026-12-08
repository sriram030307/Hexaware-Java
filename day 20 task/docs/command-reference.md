# Git command reference

| Command | Purpose |
|---|---|
| `git init` | Create a local repository |
| `git config user.name/email` | Set commit identity |
| `git add` / `git commit` | Stage and save a snapshot |
| `git switch -c feature/name` | Create and switch to a branch |
| `git push -u origin branch` | Publish branch and set upstream |
| `git fetch` / `git pull` | Fetch updates / fetch and integrate |
| `git merge` | Integrate branch history |
| `git rebase` | Replay commits on a new base; rewrites local commit IDs |
| `git stash push -m` / `git stash pop` | Temporarily save and restore working changes |
| `git reflog` | Inspect recent local reference movements; recover lost commit IDs |
| `git revert SHA` | Safely undo a published commit with a new commit |
| `git reset` | Move current branch pointer; avoid rewriting shared history |
| `git tag -a v1.0.0` | Create annotated release tag |
| `git cherry-pick SHA` | Apply a selected commit on current branch |
| `git bisect start/good/bad` | Binary-search history for a regression |

## Merge vs fast-forward
A merge commit records the integration point and both parent histories. Fast-forward moves the target branch pointer forward when it has no divergent commits, creating a linear history.
