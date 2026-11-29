package io.heapy.kotmark.ext.github

import io.heapy.kotmark.Extension
import kotlin.test.Test
import kotlin.test.assertFailsWith

class GitHubExtensionsJvmTest {
    @Test
    fun callersCannotChangeThePreset() {
        val preset = GitHubExtensions.create()
        assertFailsWith<UnsupportedOperationException> { (preset as MutableList<Extension>).clear() }
    }
}
