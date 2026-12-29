# simple_in_app_review

A Flutter plugin that asks the App Store or Google Play to show its review
prompt, so that users can rate your app without leaving it.

```dart
await requestReview();
```

That is the whole API: one function, which never interrupts your app and adds no
Dart dependency other than Flutter.

## Supported platforms

| Platform | Minimum version    | Store       |
| -------- | ------------------ | ----------- |
| iOS      | 15.0               | App Store   |
| Android  | 7.0 (API level 24) | Google Play |

The plugin requires Flutter 3.44 or later. On iOS, it works with both Swift
Package Manager and CocoaPods. On any other platform, the call throws Flutter's
usual `MissingPluginException`.

## Installation

```bash
flutter pub add simple_in_app_review
```

There is nothing else to set up.

## Usage

```dart
import 'package:simple_in_app_review/simple_in_app_review.dart';

Future<void> onWorkoutCompleted() async {
  await saveWorkout();
  await requestReview();
}
```

A review request is only a request: the store alone decides whether to show the
review prompt. Your app cannot know whether the prompt appeared, nor whether the
user left a review.

### When to make a review request

Make it after a moment the user enjoyed: a level completed, a workout finished,
a third successful export. Avoid asking at launch, or in the middle of a task.

**Do not make it from a button.** The review prompt may not appear, so the user
could tap the button and see nothing happen. For a "Rate this app" button, open
the [store listing](#rate-this-app-button) instead.

### What `await` waits for

- **On Android**, the future completes when Google Play reports that the review
  flow has ended, so you can wait for it before moving on.
- **On iOS**, it completes immediately, as soon as the request has been made.
  Apple does not report when the prompt is closed.

### "Rate this app" button

The store listing is your app's public page in the store, where a user can
always leave a review. Open it with a plain link, for example with
[`url_launcher`](https://pub.dev/packages/url_launcher):

- **App Store**: `https://apps.apple.com/app/id<APP_ID>?action=write-review`,
  where `<APP_ID>` is the numeric Apple ID of your app in App Store Connect.
- **Google Play**: `https://play.google.com/store/apps/details?id=<PACKAGE>`,
  where `<PACKAGE>` is your Android application ID.

## Why the review prompt may not appear

Often, nothing is wrong. These cases are normal, and the store does not tell your
app about them, so do not expect a line in the log:

- **The quota is reached.** Each store limits how often a user sees the prompt,
  and can change that limit at any time. Apple currently documents a maximum of
  three times in 365 days; Google Play does not publish its limit.
- **The app comes from TestFlight.** The prompt never appears in TestFlight
  builds.
- **The user turned it off.** On iOS, "In-App Ratings & Reviews" can be disabled
  in the App Store settings.
- **The user has already left a review.** The store may not ask them again.
- **The Google account cannot review the app.** See
  [how to test on Android](#android).

### Failed requests

A failed request is one that could not be handed to the store, for example
because Google Play is missing from the device. It is silent: the future
completes normally, and the reason goes to the native log, in a line that starts
with `Review request not made`.

- **Android**: run `adb logcat -s simple_in_app_review`, or filter Logcat on the
  tag `simple_in_app_review`.
- **iOS**: look at the Xcode console, or filter the Console app on the subsystem
  `simple_in_app_review`.

## How to test

### iOS

Run your app from Xcode or with `flutter run`, on a simulator or a device. In
development, the review prompt appears at every request, whatever the quota.
Do not test with TestFlight, where it never appears.

### Android

The review prompt only appears for an app that Google Play knows. Upload yours
to one of these:

- **The internal test track**, where the quota does not apply. Once the app has
  been installed from Google Play, you can also run local builds on that device.
- **Internal app sharing**, which is faster, but the prompt's submit button is
  disabled.

If the prompt does not appear, check that the Google account on the device:

- is the primary account, and the one selected in Google Play
- is one of your testers, for the internal test track
- has installed the app from Google Play at least once
- has not already reviewed the app
- is not a managed account, such as a company account

To see a failed request, run your app on an emulator without Google Play: the
app carries on, and the reason is in Logcat.

## Contributing

The scope of this plugin is deliberately narrow. Read the
[contributing guide](https://github.com/Raphael87-FR/simple_in_app_review/blob/main/CONTRIBUTING.md)
before you open a pull request.
