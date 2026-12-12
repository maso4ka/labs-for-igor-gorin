package ru.nsu.ineverovich.task151.markdown.inline;

import java.util.Objects;
import ru.nsu.ineverovich.task151.markdown.Element;

/** Текст без изменений или с одним из видов строчного форматирования. */
public class Text extends Element {
    /**
     * Создаёт текст без дополнительных маркеров.
     *
     * @param value исходная строка
     */
    public Text(String value) {
        super(value);
    }

    private Text(String marker, String value) {
        super(marker + Objects.requireNonNull(value) + marker);
    }

    /** Полужирный текст. */
    public static final class Bold extends Text {
        /**
         * Выделяет текст полужирным.
         *
         * @param value содержимое выделения
         */
        public Bold(String value) {
            super("**", value);
        }
    }

    /** Курсив. */
    public static final class Italic extends Text {
        /**
         * Выделяет текст курсивом.
         *
         * @param value содержимое выделения
         */
        public Italic(String value) {
            super("*", value);
        }
    }

    /** Зачёркнутый текст. */
    public static final class StrikeThrough extends Text {
        /**
         * Зачёркивает текст.
         *
         * @param value содержимое выделения
         */
        public StrikeThrough(String value) {
            super("~~", value);
        }
    }

    /** Однострочный фрагмент кода. */
    public static final class Code extends Text {
        /**
         * Обрамляет код обратными кавычками.
         *
         * @param value строка кода
         */
        public Code(String value) {
            super(delimiter(singleLine(value), 1), pad(value));
        }

        private static String pad(String value) {
            if (value.startsWith("`") || value.endsWith("`")
                    || (value.startsWith(" ") && value.endsWith(" ") && !value.isBlank())) {
                return " " + value + " ";
            }
            return value;
        }
    }
}
