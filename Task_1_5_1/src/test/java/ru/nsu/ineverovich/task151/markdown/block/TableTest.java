package ru.nsu.ineverovich.task151.markdown.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import ru.nsu.ineverovich.task151.markdown.inline.Text;

class TableTest {
    @Test
    void matchesAssignmentExample() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .addRow(3, 3)
                .addRow(4, new Text.Bold("6"))
                .addRow(5, 3)
                .build();
        String expected = """
                | Index | Random |
                | -----:| ------ |
                |     1 | **8**  |
                |     2 | 2      |
                |     3 | 3      |
                |     4 | **6**  |
                |     5 | 3      |""";
        assertEquals(expected, table.toString());
    }

    @Test
    void centersValuesAndExpandsColumnForLongestCell() {
        Table table = new Table.Builder().addRow("X").addRow("12345")
                .withAlignments(Table.ALIGN_CENTER).build();
        assertEquals("|   X   |\n|:-----:|\n| 12345 |", table.toString());
    }

    @Test
    void escapesPipesAndLineBreaksInsideCells() {
        Table table = new Table.Builder().addRow("A|B").addRow("x\r\ny").build();
        assertEquals("| A\\|B   |\n| ------ |\n| x<br>y |", table.toString());
    }

    @Test
    void rowLimitExcludesHeader() {
        Table.Builder builder = new Table.Builder().withRowLimit(0).addRow("X");
        assertThrows(IllegalStateException.class, () -> builder.addRow(1));
        assertEquals("| X   |\n| --- |", builder.build().toString());
        builder.withRowLimit(1).addRow(1);
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(0));
        assertThrows(IllegalArgumentException.class, () -> builder.withRowLimit(-1));
        assertThrows(IllegalStateException.class, () -> builder.addRow(2));
    }

    @Test
    void rejectsMissingOrInconsistentColumns() {
        Table.Builder builder = new Table.Builder();
        assertThrows(IllegalStateException.class, builder::build);
        assertThrows(IllegalArgumentException.class, builder::addRow);
        builder.withAlignments(Table.ALIGN_LEFT, Table.ALIGN_RIGHT);
        assertThrows(IllegalArgumentException.class, () -> builder.addRow("X"));
        builder.addRow("X", "Y");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1, 2, 3));
        assertThrows(IllegalArgumentException.class,
                () -> builder.withAlignments(Table.ALIGN_LEFT));
    }

    @Test
    void builderChangesDoNotAffectPreviousTables() {
        Table.Builder builder = new Table.Builder().addRow("X");
        Table first = builder.build();
        Table second = builder.addRow(1).build();
        Table same = new Table.Builder().addRow("X").build();
        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, second);
    }
}
