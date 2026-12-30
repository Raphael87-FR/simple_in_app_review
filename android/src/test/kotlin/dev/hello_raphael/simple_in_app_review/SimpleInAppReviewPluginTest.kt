package dev.hello_raphael.simple_in_app_review

import android.app.Activity
import android.os.Looper
import com.google.android.gms.tasks.TaskCompletionSource
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.testing.FakeReviewManager
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.MethodCall
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import java.lang.reflect.Proxy

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SimpleInAppReviewPluginTest {
    @Test
    fun `launches the flow with the current activity when it changed after the call`() {
        val googleFake = FakeReviewManager(RuntimeEnvironment.getApplication())
        val reviewInfo = TaskCompletionSource<ReviewInfo>()
        val manager = ScriptedReviewManager(googleFake, onRequest = { reviewInfo.task })
        val plugin = SimpleInAppReviewPlugin().apply { reviewManager = manager }
        val result = RecordingResult()
        val newActivity = buildActivity()

        plugin.onAttachedToActivity(bindingFor(buildActivity()))
        plugin.onMethodCall(MethodCall("requestReview", null), result)
        plugin.onDetachedFromActivityForConfigChanges()
        plugin.onReattachedToActivityForConfigChanges(bindingFor(newActivity))
        reviewInfo.setResult(googleFake.requestReviewFlow().result)
        shadowOf(Looper.getMainLooper()).idle()

        assertEquals(listOf(newActivity), manager.launchedWith)
        assertEquals(listOf("success(null)"), result.replies)
    }

    private fun buildActivity() = Robolectric.buildActivity(Activity::class.java).get()

    /** The plugin only reads the activity: any other call fails the test. */
    private fun bindingFor(activity: Activity) =
        Proxy.newProxyInstance(javaClass.classLoader, arrayOf(ActivityPluginBinding::class.java)) { _, method, _ ->
            check(method.name == "getActivity") { "unexpected call to ${method.name}" }
            activity
        } as ActivityPluginBinding
}
