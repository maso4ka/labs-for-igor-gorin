package ru.nsu.ineverovich.task151.markdown.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import ru.nsu.ineverovich.task151.markdown.Element;

class InlineTest {
    @Test
    void formatsText() {
        assertEquals("Привет", new Text("Привет").toString());
        assertEquals("**важно**", new Text.Bold("важно").toString());
        assertEquals("*слово*", new Text.Italic("слово").toString());
        assertEquals("~~старое~~", new Text.StrikeThrough("старое").toString());
    }

    @Test
    void distinguishesTextAndFormattingWithIdenticalMarkup() {
        Element bold = new Text.Bold("a");
        Set<Element> elements = new HashSet<>();
        elements.add(bold);
        elements.add(new Text.Bold("a"));
        elements.add(new Text("**a**"));
        assertEquals(2, elements.size());
        assertNotEquals(bold, new Text.Bold("b"));
        assertNotEquals(bold, null);
        assertNotEquals(bold, bold.toString());
    }

    @Test
    void preservesBackticksAndSpacesInCode() {
        assertEquals("`x + y`", new Text.Code("x + y").toString());
        assertEquals("``a`b``", new Text.Code("a`b").toString());
        assertEquals("``` ``x` ```", new Text.Code("``x`").toString());
        assertEquals("`  x  `", new Text.Code(" x ").toString());
        assertThrows(IllegalArgumentException.class, () -> new Text.Code("a\nb"));
    }

    @Test
    void escapesLinkDelimiters() {
        Link link = new Link("docs [RU]", "docs/a (1).md");
        assertEquals("[docs \\[RU\\]](docs/a%20%281%29.md)", link.toString());
        assertEquals(link, new Link("docs [RU]", "docs/a (1).md"));
        assertNotEquals(link, new Link("docs [RU]", "other.md"));
        assertThrows(IllegalArgumentException.class, () -> new Link("x", "a\rb"));
    }

    @Test
    void embedsImageWithAlternativeText() {
        Image image = new Image("Схема", "img.png");
        assertEquals("![Схема](img.png)", image.toString());
        assertEquals(image, new Image("Схема", "img.png"));
        assertNotEquals(image, new Image("", "img.png"));
    }
}
