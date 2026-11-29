# GitHub extension preset

Add the `kotmark-ext-github` module to enable autolinks, footnotes, alerts,
strikethrough, tables, and task list items with their default settings.
Share the list between the parser and renderer.

```kotlin
import io.heapy.kotmark.ext.github.GitHubExtensions
import io.heapy.kotmark.parser.parser
import io.heapy.kotmark.renderer.html.htmlRenderer

val enabled = GitHubExtensions.create()
val document = parser { extensions(enabled) }.parse("- [x] ~~draft~~")
val html = htmlRenderer { extensions(enabled) }.render(document)
```

To customize individual extensions, compose your own list with `extensions { … }`.
