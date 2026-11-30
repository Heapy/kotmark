package io.heapy.kotmark.test

import kotlin.test.Test

class ListTightLooseTest : CoreRenderingTestCase() {
    @Test
    fun tightListWithBlankLineInUnclosedFencedCodeBlock() {
        assertRendering(
            "- a\n- ```\n\n- b\n",
            """
                |<ul>
                |<li>a</li>
                |<li>
                |<pre><code>
                |</code></pre>
                |</li>
                |<li>b</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightOuterWithBlankLineInNestedFencedCodeBlock() {
        assertRendering(
            "- - ```\n\n  b\n",
            """
                |<ul>
                |<li>
                |<ul>
                |<li>
                |<pre><code>
                |</code></pre>
                |</li>
                |</ul>
                |b</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseBlankLineAfterFencedCodeBlockInBlockQuote() {
        assertRendering(
            "- > ```\n\n- b\n",
            """
                |<ul>
                |<li>
                |<blockquote>
                |<pre><code></code></pre>
                |</blockquote>
                |</li>
                |<li>
                |<p>b</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseBlankLineAfterHtmlBlock() {
        assertRendering(
            "- <!-- comment -->\n\n  bar\n",
            """
                |<ul>
                |<li>
                |<!-- comment -->
                |<p>bar</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseBlankLineAfterIndentedCodeBlock() {
        assertRendering(
            "-     foo\n\n  bar\n",
            """
                |<ul>
                |<li>
                |<pre><code>foo
                |</code></pre>
                |<p>bar</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseBlankLineAfterSetextHeading() {
        assertRendering(
            "- foo\n  -\n\n  bar\n",
            """
                |<ul>
                |<li>
                |<h2>foo</h2>
                |<p>bar</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightListWithIndentedCodeBlock() {
        assertRendering(
            "-     foo\n\n      bar\n  baz\n",
            """
                |<ul>
                |<li>
                |<pre><code>foo
                |
                |bar
                |</code></pre>
                |baz</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightOuterWithLooseNested() {
        // The blank line separates blocks in the nested item, not in the outer item.
        assertRendering(
            "- a\n  - b\n\n    c\n  # d\n",
            """
                |<ul>
                |<li>a
                |<ul>
                |<li>
                |<p>b</p>
                |<p>c</p>
                |</li>
                |</ul>
                |<h1>d</h1>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tight() {
        assertRendering(
            "- foo\n" +
                "- bar\n" +
                "+ baz\n",
            """
                |<ul>
                |<li>foo</li>
                |<li>bar</li>
                |</ul>
                |<ul>
                |<li>baz</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun loose() {
        assertRendering(
            """
                |- foo
                |
                |- bar
                |
                |
                |- baz
                |
            """.trimMargin(),
            """
                |<ul>
                |<li>
                |<p>foo</p>
                |</li>
                |<li>
                |<p>bar</p>
                |</li>
                |<li>
                |<p>baz</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseNested() {
        assertRendering(
            """
                |- foo
                |  - bar
                |
                |
                |    baz
            """.trimMargin(),
            """
                |<ul>
                |<li>foo
                |<ul>
                |<li>
                |<p>bar</p>
                |<p>baz</p>
                |</li>
                |</ul>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseNested2() {
        assertRendering(
            """
                |- a
                |  - b
                |
                |    c
                |- d
                |
            """.trimMargin(),
            """
                |<ul>
                |<li>a
                |<ul>
                |<li>
                |<p>b</p>
                |<p>c</p>
                |</li>
                |</ul>
                |</li>
                |<li>d</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseOuter() {
        assertRendering(
            """
                |- foo
                |  - bar
                |
                |
                |  baz
            """.trimMargin(),
            """
                |<ul>
                |<li>
                |<p>foo</p>
                |<ul>
                |<li>bar</li>
                |</ul>
                |<p>baz</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseListItem() {
        assertRendering(
            "- one\n" +
                "\n" +
                "  two\n",
            """
                |<ul>
                |<li>
                |<p>one</p>
                |<p>two</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightWithBlankLineAfter() {
        assertRendering(
            "- foo\n" +
                "- bar\n" +
                "\n",
            """
                |<ul>
                |<li>foo</li>
                |<li>bar</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightListWithCodeBlock() {
        assertRendering(
            """
                |- a
                |- ```
                |  b
                |
                |
                |  ```
                |- c
                |
            """.trimMargin(),
            """
                |<ul>
                |<li>a</li>
                |<li>
                |<pre><code>b
                |
                |
                |</code></pre>
                |</li>
                |<li>c</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun tightListWithCodeBlock2() {
        assertRendering(
            """
                |* foo
                |  ```
                |  bar
                |
                |  ```
                |  baz
                |
            """.trimMargin(),
            """
                |<ul>
                |<li>foo
                |<pre><code>bar
                |
                |</code></pre>
                |baz</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseEmptyListItem() {
        assertRendering(
            "* a\n" +
                "*\n" +
                "\n" +
                "* c",
            """
                |<ul>
                |<li>
                |<p>a</p>
                |</li>
                |<li></li>
                |<li>
                |<p>c</p>
                |</li>
                |</ul>
                |
            """.trimMargin(),
        )
    }

    @Test
    fun looseBlankLineAfterCodeBlock() {
        assertRendering(
            """
                |1. ```
                |   foo
                |   ```
                |
                |   bar
            """.trimMargin(),
            """
                |<ol>
                |<li>
                |<pre><code>foo
                |</code></pre>
                |<p>bar</p>
                |</li>
                |</ol>
                |
            """.trimMargin(),
        )
    }
}
