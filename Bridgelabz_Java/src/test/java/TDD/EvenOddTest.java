/*
 * Question: Test whether numbers are classified as even or odd.
 * Input: 8, 7, 0
 * Expected output: Even, Odd, Even
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EvenOddTest {
    // Verify an even number and an odd number.
    @Test
    void normalCase() {
        EvenOdd checker = new EvenOdd();
        assertEquals("Even", checker.check(8));
        assertEquals("Odd", checker.check(7));
    }

    // Zero is even because it is divisible by two.
    @Test
    void boundaryCase() {
        assertTrue(new EvenOdd().isEven(0));
    }
}
