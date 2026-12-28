/*
 * Q9. Handle array index errors gracefully
 * Practice the problem with a small runnable example.
 */
package ExceptionHandling.Module2;

public class SafeArrayAccess {
    // Demonstrate this operation using the relevant Java API.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] values = {
            10, 20
        };
        try {
            System.out.println(values[5]);
        } catch(ArrayIndexOutOfBoundsException error) {
            System.out.println("Invalid array index: " + error.getMessage());
        }
    }
}
