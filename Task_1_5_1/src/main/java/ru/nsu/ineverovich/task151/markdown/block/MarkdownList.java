package ru.nsu.ineverovich.task151.markdown.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;
import ru.nsu.ineverovich.task151.markdown.Element;
import ru.nsu.ineverovich.task151.markdown.inline.Text;

/** Маркированный или нумерованный список. */
public final class MarkdownList extends Element {
    private MarkdownList(Builder builder) {
        super(builder.format());
    }

    /** Построитель списка с сохранением порядка добавления пунктов. */
    public static final class Builder {
        private final List<Element> items = new ArrayList<>();
        private boolean ordered;

        /** Создаёт построитель маркированного списка. */
        public Builder() {
        }

        /**
         * Включает нумерацию с единицы.
         *
         * @return текущий построитель
         */
        public Builder ordered() {
            ordered = true;
            return this;
        }

        /**
         * Добавляет текстовый пункт.
         *
         * @param text текст пункта
         * @return текущий построитель
         */
        public Builder add(String text) {
            return add(new Text(text));
        }

        /**
         * Добавляет пункт с разметкой.
         *
         * @param element содержимое пункта
         * @return текущий построитель
         */
        public Builder add(Element element) {
            items.add(Objects.requireNonNull(element));
            return this;
        }

        /**
         * Собирает список из добавленных пунктов.
         *
         * @return готовый список
         */
        public MarkdownList build() {
            return new MarkdownList(this);
        }

        private String format() {
            StringJoiner lines = new StringJoiner("\n");
            int number = 1;
            for (Element item : items) {
                String prefix = ordered ? number + ". " : "- ";
                String indent = " ".repeat(prefix.length());
                lines.add(prefix + item.toString().replaceAll("\\R", "\n" + indent));
                number++;
            }
            return lines.toString();
        }
    }
}
