## 0.1.2

- iOS: a review request made while the app is in the foreground but not active
  yet, for example while it opens or behind a system alert, now reaches the App
  Store instead of being lost.
- The README and the pub.dev page show the review prompt on iOS and Android.

## 0.1.1

- Android: if Google Play throws as soon as the request is made,
  `requestReview()` now completes normally and logs the reason, instead of
  throwing a `PlatformException`.
- The README explains when not to ask for a review, how to guard unsupported
  platforms, and how to test an app with a fake `requestReview`.

## 0.1.0

- First release: `requestReview()` asks the App Store (iOS 15 and later) or
  Google Play (Android 7.0 and later) to show its review prompt.
