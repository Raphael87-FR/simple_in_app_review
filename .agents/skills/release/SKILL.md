---
name: release
description: Release a version of the plugin end to end - version bump, pub.dev, Git tag and GitHub release. Use for /release, a version change, or to finish a release that stopped partway.
---

# Release simple_in_app_review

A release request covers the whole chain: bump, checks, branch, commit, push, PR with auto-merge, publication, tag and GitHub release. Move from one step to the next without asking, except at the **go-ahead** before pub.dev. If asked only to prepare the release, stop at that point too.

## 1. Find where the release stands

A release has four separate states. Read each one, and tell a confirmed absence from a network error:

- the version in `pubspec.yaml` on `origin/main`, and any open version PR
- the versions on pub.dev: `curl -s https://pub.dev/api/packages/simple_in_app_review`
- the remote tag: `git ls-remote --tags origin`
- the GitHub release: `gh release view vX.Y.Z`

Resume at the first missing one. If the working tree has changes, name them and stop.

For a new version, read every commit since the last tag. If the user gave no version, propose one and wait for the answer. Before 1.0.0, pub.dev treats a minor bump as breaking: patch for fixes and compatible additions, minor for a breaking change.

## 2. Bump on a branch

From an up-to-date `main`, create `chore/release-X.Y.Z` and change:

- `version` in `pubspec.yaml`
- `s.version` in `ios/simple_in_app_review.podspec`
- `CHANGELOG.md`: a new entry at the top, limited to what a developer using the plugin notices, in the terms of `GLOSSARY.md`. CI, tests and internal documentation stay out.
- `example/pubspec.lock`, by running `flutter pub get` in `example/`

Run the checks of `CONTRIBUTING.md`. Commit as `chore: prepare version X.Y.Z`, then run `flutter pub publish --dry-run`: this step is done when it reports 0 warnings. Before the commit, it always warns about modified files.

Push, open the PR and turn on auto-merge.

## 3. Go-ahead

Once the PR is merged, update local `main` and record its SHA: this is the **release commit**. Everything that follows uses it.

Ready means that:

- `HEAD` is the release commit and `git status --porcelain` is empty, because pub.dev receives the local files, not those on GitHub
- CI has passed on the release commit. A job that failed on a download (such as Maven Central's `429 Too Many Requests`) can be rerun with `gh run rerun <id> --failed`; any other failure stops the release
- the dry run reports 0 warnings

Then show the version, the release commit and the changelog entry, and **wait for an explicit go-ahead**. A version published on pub.dev can never be replaced. The original release request, an approval of the PR and the merge are not this go-ahead. Once given, it also covers the tag and the GitHub release.

## 4. Publish

1. **pub.dev**: run `flutter pub publish --force`, which skips a confirmation that the go-ahead already gave. If it asks to sign in, give the user `flutter pub publish` to run in their own terminal. After an error, read the versions on pub.dev before trying again. Done when the API lists the new version, which can take a few minutes.
2. **Tag**: `git tag -a vX.Y.Z -m "simple_in_app_review X.Y.Z" <release commit>`, then `git push origin vX.Y.Z`. An existing tag never moves.
3. **GitHub release**: `gh release create vX.Y.Z --verify-tag --title "X.Y.Z" --notes-file <file>`. The notes are the changelog entry, followed by `Package: https://pub.dev/packages/simple_in_app_review/versions/X.Y.Z`.

The release is complete when pub.dev, the remote tag and the GitHub release all show the new version, and the tag points to the release commit. Report the pub.dev and GitHub links.
