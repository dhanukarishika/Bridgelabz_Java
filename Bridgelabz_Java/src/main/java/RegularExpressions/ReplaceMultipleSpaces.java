/*
 * Q10. Normalize spaces using regex
 * Practice the problem with a small runnable example.
 */
package RegularExpressions;

public class ReplaceMultipleSpaces {
    // Match text against a regular expression and display the result.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String input = "Java    is   fun";
        System.out.println(input.trim().replaceAll("\\s+", " "));
    }
}
