/*
 * Q9. Use a method reference to transform text
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaMethodReference {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Function < String, String > converter = String:: trim;
        System.out.println(converter.apply("  hello  "));
    }
}
