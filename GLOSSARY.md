# Simple In-App Review

A Flutter plugin that lets an app ask its user for a store review without leaving the app. The store, not the app, decides what the user sees.

## Language

**Review Request**:
The app's call asking the **Store** to show the **Review Prompt**. It is a request, never a guarantee.
_Avoid_: Review, rating request, showing the prompt

**Review Prompt**:
The rating window owned and drawn by the **Store**, which may or may not appear after a **Review Request**.
_Avoid_: Dialog, popup, card, review flow

**Store**:
The service that receives a **Review Request**: the App Store on iOS, Google Play on Android.
_Avoid_: Market, platform

**Store Listing**:
The app's public page in the **Store**, where a user can always leave a review.
_Avoid_: Store page, app page

**Quota**:
The limit a **Store** sets, and can change at any time, on how often the **Review Prompt** appears. Reaching it is not a **Failed Request**, and the app is never told.
_Avoid_: Rate limit, throttling

**Failed Request**:
A **Review Request** that could not be handed to the **Store**, for example because Google Play is missing. A prompt that simply did not appear is not one.
_Avoid_: Error, unavailable, refused request
