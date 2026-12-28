/*
 * Q6. Transform strings using Function
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaUppercase {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Function < String, String > upper = s -> s.toUpperCase();
        System.out.println(upper.apply("java"));
    }
}
