/*
 * Q8. Calculate factorial with input validation
 * Implement factorial and verify normal and invalid-input cases.
 */
package TDD;

public class FactorialService {
    // Calculate the factorial only for values that fit in a long.
    public static long factorial(int number) {
        if(number < 0 || number > 20) {
            throw new IllegalArgumentException("Expected a number from 0 to 20");
        }
        long result = 1;
        for(int i = 2; i <= number; i++) {
            result *= i;
        }
        return result;
    }
    // Verify normal cases and an invalid boundary without external libraries.
    public static void runChecks() {
        if(factorial(0) != 1 || factorial(5) != 120) {
            throw new AssertionError("Factorial examples failed");
        }
        try {
            factorial(- 1);
            throw new AssertionError("Negative values must be rejected");
        } catch(IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }
    public static void main(String[] args) {
        runChecks();
        System.out.println("Factorial checks passed; 5! = " + factorial(5));
    }
}
