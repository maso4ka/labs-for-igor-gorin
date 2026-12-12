package ru.nsu.ineverovich.task151.markdown.block;

import ru.nsu.ineverovich.task151.markdown.Element;

/** Блок кода с необязательным указанием языка. */
public final class CodeBlock extends Element {
    private static final int MIN_FENCE_LENGTH = 3;

    /**
     * Создаёт блок без подсветки синтаксиса.
     *
     * @param code исходный код
     */
    public CodeBlock(String code) {
        this("", code);
    }

    /**
     * Создаёт блок с указанием языка.
     *
     * @param language язык для подсветки
     * @param code исходный код
     */
    public CodeBlock(String language, String code) {
        super(format(singleLine(language), code));
    }

    private static String format(String language, String code) {
        if (language.contains("`")) {
            throw new IllegalArgumentException("Обратная кавычка в названии языка");
        }
        String fence = delimiter(code, MIN_FENCE_LENGTH);
        String content = code.replaceAll("\\R", "\n");
        String ending = content.isEmpty() || content.endsWith("\n") ? "" : "\n";
        return fence + language + "\n" + content + ending + fence;
    }
}
