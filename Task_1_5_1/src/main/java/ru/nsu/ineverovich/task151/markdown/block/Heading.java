package ru.nsu.ineverovich.task151.markdown.block;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Заголовок с уровнем от первого до шестого. */
public final class Heading extends Element {
    private static final int MAX_LEVEL = 6;

    /**
     * Создаёт заголовок указанного уровня.
     *
     * @param level уровень заголовка
     * @param title текст заголовка
     * @throws IllegalArgumentException если уровень выходит за пределы от 1 до 6
     */
    public Heading(int level, String title) {
        super(prefix(level) + singleLine(title));
    }

    private static String prefix(int level) {
        if (level < 1 || level > MAX_LEVEL) {
            throw new IllegalArgumentException("Недопустимый уровень заголовка: " + level);
        }
        return "#".repeat(level) + " ";
    }
}
