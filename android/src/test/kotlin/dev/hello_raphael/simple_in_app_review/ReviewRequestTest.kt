package dev.hello_raphael.simple_in_app_review

import android.app.Activity
import android.os.Looper
import com.google.android.gms.tasks.TaskCompletionSource
import com.google.android.gms.tasks.Tasks
import com.google.android.play.core.review.testing.FakeReviewManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLog

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ReviewRequestTest {
    private val googleFake = FakeReviewManager(RuntimeEnvironment.getApplication())
    private val activity = Robolectric.buildActivity(Activity::class.java).get()
    private val result = RecordingResult()

    @Test
    fun `fails silently when requestReviewFlow throws`() {
        val manager = ScriptedReviewManager(googleFake, onRequest = { throw IllegalStateException("Play is broken") })

        make(manager)

        assertFailedSilently("Play is broken")
        assertEquals(emptyList<Activity>(), manager.launchedWith)
    }

    @Test
    fun `fails silently when the requestReviewFlow task fails`() {
        val manager =
            ScriptedReviewManager(googleFake, onRequest = { Tasks.forException(Exception("Play is missing")) })

        make(manager)

        assertFailedSilently("Play is missing")
        assertEquals(emptyList<Activity>(), manager.launchedWith)
    }

    @Test
    fun `fails silently when there is no current activity`() {
        make(ScriptedReviewManager(googleFake), currentActivity = null)

        assertFailedSilently("the app has no current activity")
    }

    @Test
    fun `fails silently when launchReviewFlow throws`() {
        make(ScriptedReviewManager(googleFake, onLaunch = { _, _ -> throw IllegalStateException("cannot launch") }))

        assertFailedSilently("cannot launch")
    }

    @Test
    fun `fails silently when the launchReviewFlow task fails`() {
        make(ScriptedReviewManager(googleFake, onLaunch = { _, _ -> Tasks.forException(Exception("launch failed")) }))

        assertFailedSilently("launch failed")
    }

    @Test
    fun `replies once the launched flow has completed`() {
        val flow = TaskCompletionSource<Void>()
        val manager = ScriptedReviewManager(googleFake, onLaunch = { _, _ -> flow.task })

        make(manager)
        assertEquals(listOf(activity), manager.launchedWith)
        assertEquals(emptyList<String>(), result.replies)

        flow.setResult(null)
        shadowOf(Looper.getMainLooper()).idle()
        assertEquals(listOf("success(null)"), result.replies)
        assertEquals(emptyList<String>(), pluginLogs())
    }

    private fun make(manager: ScriptedReviewManager, currentActivity: Activity? = activity) {
        ReviewRequest(manager) { currentActivity }.make(result)
        shadowOf(Looper.getMainLooper()).idle()
    }

    private fun assertFailedSilently(reason: String) {
        assertEquals(listOf("success(null)"), result.replies)
        val log = pluginLogs().single()
        assertTrue(log, log.startsWith("Review request not made"))
        assertTrue(log, log.contains(reason))
    }

    private fun pluginLogs() = ShadowLog.getLogsForTag("simple_in_app_review").map { it.msg }
}
