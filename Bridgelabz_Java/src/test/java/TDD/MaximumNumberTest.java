/*
 * Question: Test the maximum among three integer values.
 * Input: 12, 30, 18
 * Expected output: 30
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaximumNumberTest {
    // Verify the middle value can be the maximum.
    @Test
    void normalCase() {
        assertEquals(30, new MaximumNumber().findMaximum(12, 30, 18));
    }

    // Verify equal negative values are handled correctly.
    @Test
    void boundaryCase() {
        assertEquals(-3, new MaximumNumber().findMaximum(-3, -3, -9));
    }
}
