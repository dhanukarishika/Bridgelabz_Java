/*
 * Q10. Wrap and inspect an exception cause
 * Practice the problem with a small runnable example.
 */
package ExceptionHandling.Module2;

public class ChainedExceptions {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        try {
            try {
                Integer.parseInt("abc");
            } catch(NumberFormatException error) {
                throw new IllegalStateException("Unable to read configuration", error);
            }
        } catch(IllegalStateException error) {
            System.out.println(error.getCause().getClass().getSimpleName());
        }
    }
}
