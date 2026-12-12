package ru.nsu.ineverovich.task151.markdown.block;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Цитата из одной или нескольких строк. */
public final class Quote extends Element {
    /**
     * Помечает каждую строку как часть цитаты.
     *
     * @param text содержимое цитаты
     */
    public Quote(String text) {
        super("> " + text.replaceAll("\\R", "\n> "));
    }

    /**
     * Помещает элемент внутрь цитаты.
     *
     * @param element цитируемый элемент
     */
    public Quote(Element element) {
        this(element.toString());
    }
}
