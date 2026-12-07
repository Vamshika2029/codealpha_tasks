
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testTotalMarks() {
        int java = 85;
        int dbms = 90;
        int devops = 88;

        int total = java + dbms + devops;

        assertEquals(263, total);
    }

    @Test
    void testAverageMarks() {
        int total = 263;
        double average = total / 3.0;

        assertEquals(87.66666666666667, average, 0.001);
    }
}
