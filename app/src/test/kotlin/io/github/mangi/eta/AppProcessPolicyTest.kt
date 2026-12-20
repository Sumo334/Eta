package io.github.mangi.eta

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppProcessPolicyTest {
    @Test
    fun `仅主进程初始化完整 Runtime 依赖`() {
        val packageName = BuildConfig.APPLICATION_ID
        assertTrue(AppProcessPolicy.shouldInitializeFullRuntime(packageName, packageName))
        assertFalse(AppProcessPolicy.shouldInitializeFullRuntime("$packageName:voice", packageName))
        assertFalse(AppProcessPolicy.shouldInitializeFullRuntime("$packageName:voice_session", packageName))
    }
}
