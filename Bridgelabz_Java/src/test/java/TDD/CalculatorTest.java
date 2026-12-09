/*
 * Question: Test basic arithmetic operations.
 * Input: 10 and 5
 * Expected output: 15, 5, 50, 2
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    // Verify addition, subtraction, multiplication, and division.
    @Test
    void normalCase() {
        Calculator calculator = new Calculator();
        assertEquals(15, calculator.add(10, 5));
        assertEquals(5, calculator.subtract(10, 5));
        assertEquals(50, calculator.multiply(10, 5));
        assertEquals(2, calculator.divide(10, 5));
    }

    // Verify division by zero is not allowed.
    @Test
    void boundaryCase() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }
}
