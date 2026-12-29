/// Asks the store to show its review prompt without leaving the app.
library;

import 'package:flutter/services.dart';

const _channel = MethodChannel('simple_in_app_review');

/// Asks the store to show its review prompt.
///
/// The prompt may not appear: the store alone decides, and it limits how often
/// a user can see it. The app cannot know whether the prompt appeared, nor
/// whether the user left a review. For that reason, do not call this function
/// from a button: the user could tap it and see nothing happen.
///
/// On Android, the returned future completes when Google Play reports that it
/// has finished with the request. On iOS, it completes as soon as the request
/// has been made, not when the prompt is closed.
///
/// If the request cannot be handed to the store, the future still completes
/// normally and the reason is written to the native log.
///
/// Throws a [MissingPluginException] on platforms the plugin does not support.
Future<void> requestReview() => _channel.invokeMethod<void>('requestReview');
