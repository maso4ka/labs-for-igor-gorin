package ru.nsu.ineverovich.task151.markdown.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;
import ru.nsu.ineverovich.task151.markdown.Element;

/** Таблица Markdown с заголовком и выравниванием по столбцам. */
public final class Table extends Element {
    /** Выравнивание по левому краю. */
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    /** Выравнивание по правому краю. */
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;
    /** Выравнивание по центру. */
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;

    private static final int MIN_WIDTH = 3;

    private Table(Builder builder) {
        super(builder.format());
    }

    /** Положение текста в столбце. */
    public enum Alignment {
        /** По левому краю. */
        LEFT,
        /** По правому краю. */
        RIGHT,
        /** По центру. */
        CENTER;

        private String pad(String text, int width) {
            int free = width - text.length();
            int left = switch (this) {
                case LEFT -> 0;
                case RIGHT -> free;
                case CENTER -> free / 2;
            };
            return " ".repeat(left) + text + " ".repeat(free - left);
        }

        private String separator(int width) {
            String line = "-".repeat(width);
            return switch (this) {
                case LEFT -> " " + line + " ";
                case RIGHT -> " " + line + ":";
                case CENTER -> ":" + line + ":";
            };
        }
    }

    /** Построитель прямоугольной таблицы. Первая строка служит заголовком. */
    public static final class Builder {
        private final List<List<String>> rows = new ArrayList<>();
        private List<Alignment> alignments = List.of();
        private int rowLimit = Integer.MAX_VALUE;

        /** Создаёт построитель без ограничения числа строк. */
        public Builder() {
        }

        /**
         * Задаёт выравнивание для каждого столбца. По умолчанию текст прижат влево.
         *
         * @param values варианты выравнивания в порядке столбцов
         * @return текущий построитель
         */
        public Builder withAlignments(Alignment... values) {
            List<Alignment> columns = List.of(values);
            if (!rows.isEmpty() && !columns.isEmpty() && columns.size() != columnCount()) {
                throw new IllegalArgumentException("Число выравниваний не совпадает с шириной");
            }
            alignments = columns;
            return this;
        }

        /**
         * Ограничивает число строк данных без учёта заголовка.
         *
         * @param limit максимальное число строк данных
         * @return текущий построитель
         * @throws IllegalArgumentException если лимит отрицательный или уже превышен
         */
        public Builder withRowLimit(int limit) {
            if (limit < 0 || rows.size() - 1 > limit) {
                throw new IllegalArgumentException("Недопустимый лимит строк");
            }
            rowLimit = limit;
            return this;
        }

        /**
         * Добавляет строку из значений или элементов Markdown.
         *
         * @param values ячейки строки
         * @return текущий построитель
         * @throws IllegalArgumentException если число ячеек неверно
         * @throws IllegalStateException если достигнут лимит строк
         */
        public Builder addRow(Object... values) {
            if (rows.size() > rowLimit) {
                throw new IllegalStateException("Достигнут лимит строк");
            }
            if (values.length == 0 || (columnCount() != 0 && values.length != columnCount())) {
                throw new IllegalArgumentException("Неверное число ячеек");
            }
            List<String> row = new ArrayList<>();
            for (Object value : values) {
                row.add(value.toString().replace("|", "\\|").replaceAll("\\R", "<br>"));
            }
            rows.add(row);
            return this;
        }

        /**
         * Формирует таблицу по текущему содержимому построителя.
         *
         * @return готовая таблица
         * @throws IllegalStateException если не задан заголовок
         */
        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("Нужен заголовок таблицы");
            }
            return new Table(this);
        }

        private int columnCount() {
            return rows.isEmpty() ? alignments.size() : rows.get(0).size();
        }

        private List<Integer> widths() {
            List<Integer> widths = new ArrayList<>(Collections.nCopies(columnCount(), MIN_WIDTH));
            for (List<String> row : rows) {
                for (int i = 0; i < row.size(); i++) {
                    widths.set(i, Math.max(widths.get(i), row.get(i).length()));
                }
            }
            return widths;
        }

        private Alignment alignment(int column) {
            return alignments.isEmpty() ? ALIGN_LEFT : alignments.get(column);
        }

        private String formatRow(List<String> row, List<Integer> widths) {
            StringJoiner line = new StringJoiner("|", "|", "|");
            for (int i = 0; i < row.size(); i++) {
                line.add(" " + alignment(i).pad(row.get(i), widths.get(i)) + " ");
            }
            return line.toString();
        }

        private String format() {
            List<Integer> widths = widths();
            StringJoiner separator = new StringJoiner("|", "|", "|");
            for (int i = 0; i < columnCount(); i++) {
                separator.add(alignment(i).separator(widths.get(i)));
            }
            StringJoiner table = new StringJoiner("\n");
            table.add(formatRow(rows.get(0), widths));
            table.add(separator.toString());
            for (int i = 1; i < rows.size(); i++) {
                table.add(formatRow(rows.get(i), widths));
            }
            return table.toString();
        }
    }
}
