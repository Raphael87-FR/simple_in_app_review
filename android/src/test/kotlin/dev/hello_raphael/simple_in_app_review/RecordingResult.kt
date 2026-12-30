package dev.hello_raphael.simple_in_app_review

import io.flutter.plugin.common.MethodChannel

/** Records every reply sent to Dart, in order. */
internal class RecordingResult : MethodChannel.Result {
    val replies = mutableListOf<String>()

    override fun success(result: Any?) {
        replies += "success($result)"
    }

    override fun error(errorCode: String, errorMessage: String?, errorDetails: Any?) {
        replies += "error($errorCode)"
    }

    override fun notImplemented() {
        replies += "notImplemented"
    }
}
