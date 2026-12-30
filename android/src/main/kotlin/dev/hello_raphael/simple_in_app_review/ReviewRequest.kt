package dev.hello_raphael.simple_in_app_review

import android.app.Activity
import android.util.Log
import com.google.android.gms.tasks.Tasks
import com.google.android.play.core.review.ReviewManager
import io.flutter.plugin.common.MethodChannel

/**
 * Makes a Review Request, and replies once whether or not it fails.
 *
 * [currentActivity] is called only when the flow is launched.
 */
internal class ReviewRequest(
    private val reviewManager: ReviewManager,
    private val currentActivity: () -> Activity?,
) {
    fun make(result: MethodChannel.Result) {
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
                val activity = checkNotNull(currentActivity()) { "the app has no current activity." }
                reviewManager.launchReviewFlow(activity, reviewInfo)
            }
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    Log.e(TAG, "Review request not made: ${task.exception?.message}")
                }
                result.success(null)
            }
    }

    private companion object {
        const val TAG = "simple_in_app_review"
    }
}
