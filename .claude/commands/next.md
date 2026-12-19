---
description: Commit, push, PR, merge the current branch, then start the next branch
argument-hint: "<next-branch-name, e.g. problem5-r05>"
---

Wrap up the current branch and start the next one. The user is authorizing every step below by running this command.

1. Show `git branch --show-current` and `git status --short`. If the current branch is `main`, stop and say so.
2. `git add -A` and commit with a short message describing the work (end with the Co-Authored-By attribution from the session reminder). Skip the commit if there is nothing to commit.
3. Push the current branch, open a PR into `main` with `gh pr create`, then `gh pr merge --squash --delete-branch`. Check with `gh pr view <n> --json state` that it is MERGED.
4. `git checkout main`, `git pull`, then create and push the new branch named `$ARGUMENTS` with `git checkout -b $ARGUMENTS` and `git push -u origin $ARGUMENTS`.
5. Reply in a few lines: the commit, the PR link, merged yes/no, and the new branch name. Do not compile or run anything unless asked. If any step fails, stop and report it.
