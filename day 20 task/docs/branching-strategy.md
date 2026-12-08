# Branching strategy recommendations

## Payments team (four developers)
Use short-lived feature branches with mandatory peer review and protected main. It suits parallel feature work and provides a review gate for sensitive payment changes. Keep branches short to reduce integration conflicts.

## Healthcare reporting team
A lightweight GitFlow-style `develop` plus release branches is reasonable where controlled release stabilization and planned release tags matter. Require CI and review on all merges; use `revert` for shared-branch fixes.

## Retail pricing team (weekly releases)
Prefer trunk-based development with very short-lived branches, small reviewed changes, strong automated tests and feature flags. It keeps main deployable and reduces long-lived branch drift. GitFlow adds release-branch overhead for weekly shipping.

These are recommendations based on the scenarios in the assignment, not universal rules.
