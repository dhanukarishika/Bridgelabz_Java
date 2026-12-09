/*
 * Question: Check whether a text reads the same forwards and backwards.
 * Input: "madam", "hello"
 * Expected output: true, false
 */
package TDD;

public class PalindromeChecker {
    // Compare characters from both ends of the text.
    public boolean isPalindrome(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
