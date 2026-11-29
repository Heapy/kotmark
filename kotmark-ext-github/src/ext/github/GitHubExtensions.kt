package io.heapy.kotmark.ext.github

import io.heapy.kotmark.Extension
import io.heapy.kotmark.ext.autolink.AutolinkExtension
import io.heapy.kotmark.ext.footnotes.FootnotesExtension
import io.heapy.kotmark.ext.gfm.alerts.AlertsExtension
import io.heapy.kotmark.ext.gfm.strikethrough.StrikethroughExtension
import io.heapy.kotmark.ext.gfm.tables.TablesExtension
import io.heapy.kotmark.ext.task.list.items.TaskListItemsExtension
import kotlin.jvm.JvmStatic

/** Default extensions for Markdown features supported by GitHub. */
object GitHubExtensions {
    /** Creates a read-only list to share between a parser and its renderers. */
    @JvmStatic
    fun create(): List<Extension> = buildList {
        add(AutolinkExtension.create())
        add(FootnotesExtension.create())
        add(AlertsExtension.create())
        add(StrikethroughExtension.create())
        add(TablesExtension.create())
        add(TaskListItemsExtension.create())
    }
}
