/*
 * Question: Test palindrome detection for strings.
 * Input: "madam", "hello"
 * Expected output: true, false
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {
    // Verify a palindrome and a non-palindrome.
    @Test
    void normalCase() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.isPalindrome("madam"));
        assertFalse(checker.isPalindrome("hello"));
    }

    // An empty string reads the same in both directions.
    @Test
    void boundaryCase() {
        assertTrue(new PalindromeChecker().isPalindrome(""));
    }
}
