/*
 * Question: Provide basic string operations for a text value.
 * Input: reverse("Java"), countVowels("Education")
 * Expected output: avaJ, 5
 */
package TDD;

public class StringService {
    // Reverse the given sequence of characters.
    public String reverse(String text) {
        validate(text);
        return new StringBuilder(text).reverse().toString();
    }

    // Count vowels without distinguishing uppercase and lowercase.
    public int countVowels(String text) {
        validate(text);
        int count = 0;
        for (char character : text.toLowerCase(java.util.Locale.ROOT).toCharArray()) {
            if ("aeiou".indexOf(character) >= 0) {
                count++;
            }
        }
        return count;
    }

    // Reject null inputs to keep the contract consistent.
    private void validate(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
    }
}
