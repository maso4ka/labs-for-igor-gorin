package ru.nsu.ineverovich.task151.markdown;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Неизменяемый элемент Markdown. Равенство учитывает тип элемента и его разметку. */
public abstract class Element {
    private static final Pattern BACKTICKS = Pattern.compile("`+");

    private final String markdown;

    /**
     * Сохраняет готовую разметку элемента.
     *
     * @param markdown текст в формате Markdown
     */
    protected Element(String markdown) {
        this.markdown = Objects.requireNonNull(markdown);
    }

    /**
     * Проверяет содержимое однострочного элемента.
     *
     * @param value исходный текст
     * @return текст без изменений
     * @throws IllegalArgumentException если текст содержит перенос строки
     */
    protected static String singleLine(String value) {
        if (value.contains("\n") || value.contains("\r")) {
            throw new IllegalArgumentException("Ожидалась одна строка");
        }
        return value;
    }

    /**
     * Подбирает разделитель длиннее любой серии обратных кавычек внутри кода.
     *
     * @param code исходный код
     * @param minimum минимальная длина разделителя
     * @return последовательность обратных кавычек
     */
    protected static String delimiter(String code, int minimum) {
        Matcher matcher = BACKTICKS.matcher(code);
        int length = minimum;
        while (matcher.find()) {
            length = Math.max(length, matcher.group().length() + 1);
        }
        return "`".repeat(length);
    }

    @Override
    public final String toString() {
        return markdown;
    }

    @Override
    public final boolean equals(Object other) {
        return other instanceof Element element && getClass() == element.getClass()
                && markdown.equals(element.markdown);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(getClass(), markdown);
    }
}
