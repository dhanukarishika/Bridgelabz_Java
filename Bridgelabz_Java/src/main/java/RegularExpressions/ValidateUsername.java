/*
 * Q9. Validate a username using regex
 * Practice the problem with a small runnable example.
 */
package RegularExpressions;

public class ValidateUsername {
    // Match text against a regular expression and display the result.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String username = "Java_User7";
        System.out.println(username.matches("[A-Za-z][A-Za-z0-9_]{4,14}"));
    }
}
