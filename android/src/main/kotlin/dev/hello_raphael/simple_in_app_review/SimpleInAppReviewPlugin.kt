package dev.hello_raphael.simple_in_app_review

import android.app.Activity
import android.util.Log
import com.google.android.gms.tasks.Tasks
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.embedding.engine.plugins.activity.ActivityAware
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel

class SimpleInAppReviewPlugin : FlutterPlugin, ActivityAware, MethodChannel.MethodCallHandler {
    private lateinit var channel: MethodChannel
    private lateinit var reviewManager: ReviewManager
    private var activity: Activity? = null

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        reviewManager = ReviewManagerFactory.create(binding.applicationContext)
        channel = MethodChannel(binding.binaryMessenger, "simple_in_app_review")
        channel.setMethodCallHandler(this)
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
    }

    override fun onMethodCall(call: MethodCall, result: MethodChannel.Result) {
        if (call.method != "requestReview") {
            result.notImplemented()
            return
        }
        val reviewInfoRequest =
            try {
                reviewManager.requestReviewFlow()
            } catch (exception: Exception) {
                Tasks.forException(exception)
            }
        reviewInfoRequest
            // An exception thrown in this block, or by launchReviewFlow, fails the task.
            .onSuccessTask { reviewInfo ->
                // Read the activity only now: it may have changed since the call was made.
                val currentActivity = checkNotNull(activity) { "the app has no current activity." }
                reviewManager.launchReviewFlow(currentActivity, reviewInfo)
            }
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.e(TAG, "Review request not made: ${task.exception?.message}")
                }
                result.success(null)
            }
    }

    override fun onAttachedToActivity(binding: ActivityPluginBinding) {
        activity = binding.activity
    }

    override fun onReattachedToActivityForConfigChanges(binding: ActivityPluginBinding) {
        activity = binding.activity
    }

    override fun onDetachedFromActivityForConfigChanges() {
        activity = null
    }

    override fun onDetachedFromActivity() {
        activity = null
    }

    private companion object {
        const val TAG = "simple_in_app_review"
    }
}
