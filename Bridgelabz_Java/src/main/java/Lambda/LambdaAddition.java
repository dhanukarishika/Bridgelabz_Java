/*
 * Q2. Add two numbers with a lambda expression
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaAddition {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.IntBinaryOperator add = (a, b) -> a + b;
        System.out.println(add.applyAsInt(8, 5));
    }
}
