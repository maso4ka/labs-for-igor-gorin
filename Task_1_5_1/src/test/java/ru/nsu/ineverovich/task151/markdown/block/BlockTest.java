package ru.nsu.ineverovich.task151.markdown.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.nsu.ineverovich.task151.markdown.inline.Text;

class BlockTest {
    @Test
    void usesHeadingLevel() {
        assertEquals("# Глава", new Heading(1, "Глава").toString());
        assertEquals("###### Глава", new Heading(6, "Глава").toString());
        assertEquals(new Heading(2, "A"), new Heading(2, "A"));
        assertNotEquals(new Heading(1, "A"), new Heading(2, "A"));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 7})
    void rejectsInvalidHeadingLevel(int level) {
        assertThrows(IllegalArgumentException.class, () -> new Heading(level, "A"));
    }

    @Test
    void quotesEveryLineAndNestedElements() {
        Quote quote = new Quote("a\r\n\r\nb");
        assertEquals("> a\n> \n> b", quote.toString());
        assertEquals(quote, new Quote("a\n\nb"));
        assertEquals("> > **x**", new Quote(new Quote(new Text.Bold("x"))).toString());
    }

    @Test
    void representsBothTaskStates() {
        Task done = new Task("Сдать", true);
        Task open = new Task("Сдать", false);
        assertEquals("- [x] Сдать", done.toString());
        assertEquals("- [ ] Сдать", open.toString());
        assertEquals(done, new Task("Сдать", true));
        assertNotEquals(done, open);
    }

    @Test
    void keepsFencesOutsideCode() {
        CodeBlock code = new CodeBlock("java", "int x;\r\nx = 0;\r\n");
        assertEquals("```java\nint x;\nx = 0;\n```", code.toString());
        assertEquals(code, new CodeBlock("java", "int x;\nx = 0;"));
        assertEquals("````\n```\n````", new CodeBlock("```").toString());
        assertEquals("```\n```", new CodeBlock("").toString());
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock("`", ""));
        assertThrows(IllegalArgumentException.class, () -> new CodeBlock("java\nx", ""));
    }

    @Test
    void listIsIndependentOfLaterBuilderChanges() {
        MarkdownList.Builder builder = new MarkdownList.Builder().add("a").add(new Text.Bold("b"));
        MarkdownList first = builder.build();
        MarkdownList second = builder.ordered().add(new Quote("x\ny")).build();
        assertEquals("- a\n- **b**", first.toString());
        assertEquals("1. a\n2. **b**\n3. > x\n   > y", second.toString());
        assertEquals(first, new MarkdownList.Builder().add("a").add("**b**").build());
        assertNotEquals(first, second);
    }
}
