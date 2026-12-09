/*
 * Question: Test reversing text and counting vowels.
 * Input: reverse("Java"), countVowels("Education")
 * Expected output: avaJ, 5
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringServiceTest {
    // Verify reversing a word and counting vowels.
    @Test
    void normalCase() {
        StringService service = new StringService();
        assertEquals("avaJ", service.reverse("Java"));
        assertEquals(5, service.countVowels("Education"));
    }

    // Empty text has no vowels and remains empty when reversed.
    @Test
    void boundaryCase() {
        StringService service = new StringService();
        assertEquals("", service.reverse(""));
        assertEquals(0, service.countVowels(""));
    }
}
