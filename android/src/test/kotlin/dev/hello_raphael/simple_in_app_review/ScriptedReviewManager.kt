package dev.hello_raphael.simple_in_app_review

import android.app.Activity
import com.google.android.gms.tasks.Task
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.ReviewManager

/**
 * Behaves like [delegate], usually Google's `FakeReviewManager`, except for the
 * steps a test replaces. Records the activities the flow was launched with.
 */
internal class ScriptedReviewManager(
    private val delegate: ReviewManager,
    private val onRequest: () -> Task<ReviewInfo> = { delegate.requestReviewFlow() },
    private val onLaunch: (Activity, ReviewInfo) -> Task<Void> = delegate::launchReviewFlow,
) : ReviewManager {
    val launchedWith = mutableListOf<Activity>()

    override fun requestReviewFlow(): Task<ReviewInfo> = onRequest()

    override fun launchReviewFlow(activity: Activity, reviewInfo: ReviewInfo): Task<Void> {
        launchedWith += activity
        return onLaunch(activity, reviewInfo)
    }
}
