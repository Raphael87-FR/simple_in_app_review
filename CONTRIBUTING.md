# Contributing

## Scope

This plugin does one thing: `requestReview()` makes a review request, and fails
silently. The scope is deliberately narrow, so pull requests that add another
public function, report whether a request failed, or support another platform or
store will be declined.
[ADR 0001](docs/adr/0001-single-function-that-fails-silently.md) explains why.

Bug fixes and documentation improvements are welcome. For anything else, open an
issue first. Use the terms defined in the [glossary](GLOSSARY.md), and write
everything in English.

## Run the checks

From the root of the repository:

```bash
flutter pub get
dart format .
flutter analyze
flutter test
```

The Dart test covers what crosses the method channel. No automated test can
prove that the review prompt appears, so try native changes in the example app.

## Run the example app

```bash
cd example
flutter run
```

On an iOS simulator, tapping the button shows the review prompt every time. On
Android, a local build is not enough to see it: the README explains
[how to test](README.md#how-to-test) on each platform.
