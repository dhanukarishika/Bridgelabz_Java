/*
 * Q8. Generate values using Supplier
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaSupplier {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.function.Supplier < String > supplier = () -> "Generated value";
        System.out.println(supplier.get());
    }
}
