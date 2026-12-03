
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class maintest {

    @Test
    void testStatementCoverage() {
        assertEquals(1, Main.countEvenNumbers(4, 7));
        assertEquals(2, Main.countEvenNumbers(2, 6));
    }
}
