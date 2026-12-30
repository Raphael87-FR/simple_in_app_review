## 0.1.1

- Android: if Google Play throws as soon as the request is made,
  `requestReview()` now completes normally and logs the reason, instead of
  throwing a `PlatformException`.
- The README explains when not to ask for a review, how to guard unsupported
  platforms, and how to test an app with a fake `requestReview`.

## 0.1.0

- First release: `requestReview()` asks the App Store (iOS 15 and later) or
  Google Play (Android 7.0 and later) to show its review prompt.
