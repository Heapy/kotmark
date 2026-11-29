package io.heapy.kotmark.ext.github

import io.heapy.kotmark.Extension
import io.heapy.kotmark.ext.autolink.autolink
import io.heapy.kotmark.ext.footnotes.footnotes
import io.heapy.kotmark.ext.gfm.alerts.alerts
import io.heapy.kotmark.ext.gfm.strikethrough.strikethrough
import io.heapy.kotmark.ext.gfm.tables.tables
import io.heapy.kotmark.ext.task.list.items.taskListItems
import io.heapy.kotmark.extensions
import io.heapy.kotmark.parser.parser
import io.heapy.kotmark.renderer.html.htmlRenderer
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class GitHubExtensionsTest {
    private fun render(markdown: String, enabled: List<Extension>): String {
        val document = parser { extensions(enabled) }.parse(markdown)
        return htmlRenderer { extensions(enabled) }.render(document)
    }

    @Test
    fun rendersAllSixExtensionsInRegistrationOrder() {
        val manual = extensions {
            autolink()
            footnotes()
            alerts()
            strikethrough()
            tables()
            taskListItems()
        }
        val preset = GitHubExtensions.create()
        assertEquals(manual.map { it::class }, preset.map { it::class })
        val markdown = """
            | column |
            | ------ |
            | ~~old~~ |

            - [x] See https://example.com

            > [!NOTE]
            > See the note[^one].

            [^one]: A footnote.
        """.trimIndent()
        val html = render(markdown, preset)
        assertEquals(render(markdown, manual), html)
        assertContains(html, "<th>column</th>")
        assertContains(html, "<del>old</del>")
        assertContains(html, "type=\"checkbox\"")
        assertContains(html, "href=\"https://example.com\"")
        assertContains(html, "markdown-alert-note")
        assertContains(html, "class=\"footnote-ref\"")
    }

    @Test
    fun otherExtensionsStayOptIn() {
        val markdown = "---\ntitle: example\n---\n\n# Heading\n\n++insert++ ![text](/img.png){width=6}"
        assertEquals(render(markdown, emptyList()), render(markdown, GitHubExtensions.create()))
    }
}
