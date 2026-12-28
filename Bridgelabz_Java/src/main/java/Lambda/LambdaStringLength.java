/*
 * Q3. Measure string length with a lambda
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaStringLength {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Function < String, Integer > length = s -> s.length();
        System.out.println(length.apply("Collections"));
    }
}
