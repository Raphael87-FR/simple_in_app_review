# A single function that fails silently

The plugin exposes only `requestReview()`. On iOS and Android, a failed request completes normally and writes its reason to the native log instead of throwing. Neither store reports whether the prompt appeared, and Google advises continuing the normal user flow after an error, so an exception would only make every app write an empty `catch`.

## Considered Options

- **Throwing on failure**: rejected because an app that forgets to catch could have its own flow interrupted by an optional prompt.
- **`isAvailable()`**: rejected because it cannot tell whether the prompt will appear, and silent failure removes the need to check first.
- **`openStoreListing()`**: rejected because a plain link opened with `url_launcher` already does it. The README will document the links.

## Consequences

- An app cannot detect a failed request, so it cannot retry one.
- Native logs help during development only; failures in production stay invisible.
- Calling the plugin on an unsupported platform still throws Flutter's usual `MissingPluginException`, because that is a development mistake.
