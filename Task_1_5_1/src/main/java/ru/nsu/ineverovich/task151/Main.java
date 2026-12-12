package ru.nsu.ineverovich.task151;

import java.util.Random;
import ru.nsu.ineverovich.task151.markdown.block.Table;
import ru.nsu.ineverovich.task151.markdown.inline.Text;

/** Пример генерации таблицы со случайными числами. */
public final class Main {
    private static final int ROW_COUNT = 5;
    private static final int ROW_LIMIT = 8;
    private static final int VALUE_BOUND = 10;
    private static final int BOLD_THRESHOLD = 5;

    private Main() {
    }

    /**
     * Печатает таблицу, выделяя значения выше порога.
     *
     * @param args аргументы не используются
     */
    public static void main(String[] args) {
        System.out.println(randomTable(new Random()));
    }

    static Table randomTable(Random random) {
        Table.Builder table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(ROW_LIMIT)
                .addRow("Index", "Random");
        for (int index = 1; index <= ROW_COUNT; index++) {
            int value = random.nextInt(VALUE_BOUND);
            if (value > BOLD_THRESHOLD) {
                table.addRow(index, new Text.Bold(String.valueOf(value)));
            } else {
                table.addRow(index, value);
            }
        }
        return table.build();
    }
}
