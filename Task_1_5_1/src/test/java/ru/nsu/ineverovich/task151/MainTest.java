package ru.nsu.ineverovich.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void highlightsOnlyValuesAboveFive() {
        String expected = """
                | Index | Random |
                | -----:| ------ |
                |     1 | 0      |
                |     2 | **8**  |
                |     3 | **9**  |
                |     4 | **7**  |
                |     5 | 5      |""";
        assertEquals(expected, Main.randomTable(new Random(0)).toString());
    }
}
