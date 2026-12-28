/*
 * Q9. Validate email format through a small service
 * Implement email validation and check valid and invalid examples.
 */
package TDD;

public class EmailValidator {
    // Check a practical email format; this is not a complete RFC parser.
    public static boolean isValid(String email) {
        return email != null && email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }
    // Validate both accepted and rejected inputs without external libraries.
    public static void runChecks() {
        if(! isValid("student@example.com") || isValid("not-an-email") || isValid(null) || isValid("abc@domain")) {
            throw new AssertionError("Email validation checks failed");
        }
    }
    public static void main(String[] args) {
        runChecks();
        System.out.println("Email validation checks passed");
    }
}
