package ru.nsu.ineverovich.task151.markdown.inline;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Изображение с альтернативным текстом. */
public final class Image extends Element {
    /**
     * Создаёт разметку для вставки изображения.
     *
     * @param alt описание изображения
     * @param url адрес изображения
     */
    public Image(String alt, String url) {
        super("!" + Link.format(alt, url));
    }
}
