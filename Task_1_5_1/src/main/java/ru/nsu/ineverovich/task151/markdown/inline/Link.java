package ru.nsu.ineverovich.task151.markdown.inline;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Ссылка на ресурс. */
public final class Link extends Element {
    /**
     * Создаёт ссылку с подписью.
     *
     * @param label видимый текст
     * @param url адрес ресурса
     */
    public Link(String label, String url) {
        super(format(label, url));
    }

    static String format(String label, String url) {
        String title = singleLine(label).replace("\\", "\\\\")
                .replace("[", "\\[").replace("]", "\\]");
        String address = singleLine(url).replace(" ", "%20")
                .replace("(", "%28").replace(")", "%29");
        return "[" + title + "](" + address + ")";
    }
}
