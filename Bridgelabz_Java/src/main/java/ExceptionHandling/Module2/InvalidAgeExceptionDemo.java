/*
 * Q8. Demonstrate a checked age validation exception
 * Practice the problem with a small runnable example.
 */
package ExceptionHandling.Module2;

public class InvalidAgeExceptionDemo {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        try {
            int age = 15;
            if(age < 18) throw new IllegalArgumentException("Must be at least 18");
            System.out.println("Allowed");
        } catch(IllegalArgumentException error) {
            System.out.println("Validation failed: " + error.getMessage());
        }
    }
}
