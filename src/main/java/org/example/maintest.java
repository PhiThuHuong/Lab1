
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class maintest {

    @Test
    void testStatementCoverage() {
        assertEquals(1, Main.countEvenNumbers(4, 7));
        assertEquals(2, Main.countEvenNumbers(2, 6));
    }


    @Test
    void testPathCoverage() {

        // Ca 1: Ca hai so chan
        assertEquals(2, Main.countEvenNumbers(2, 4));

        // Ca 2: So thu nhat chan, so thu hai le
        assertEquals(1, Main.countEvenNumbers(2, 5));

        // Ca 3: So thu nhat le, so thu hai chan
        assertEquals(1, Main.countEvenNumbers(3, 6));

        // Ca 4: Ca hai so le
        assertEquals(0, Main.countEvenNumbers(3, 5));
    }

}
