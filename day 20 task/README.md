# Day 20 Task – Version Control with Git

This is a hands-on Git lab workspace for the three assignment scenarios. It contains sample Java repositories, reproducible local branch/conflict exercises, review checklists, command notes, and strategy recommendations.

## Start
Open a terminal in this folder. Initialize the scenario repositories separately:
- `payments-service/`
- `healthcare-reporting/`
- `retail-pricing/`

Run `scripts/setup-labs.sh` from this folder in Git Bash/macOS/Linux. The script initializes each repo, creates meaningful commits and branches, and prepares local exercises. It does not create a remote GitLab/GitHub project or raise real pull requests; push and PR evidence must be completed in your own remote account.

## Core commands
`git status`, `git add -p`, `git commit`, `git switch -c`, `git push -u origin branch`, `git log --oneline --graph --decorate --all`, `git stash`, `git stash pop`, `git reflog`, `git merge`, `git rebase`, `git tag`, `git revert`, `git cherry-pick`, `git bisect`.

## Important
Use `git revert` for undoing commits on shared branches because it adds a new inverse commit without rewriting published history. Use `reset` only for local unpublished work when appropriate. Do not force-push shared branches without team agreement.
