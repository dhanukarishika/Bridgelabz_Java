/*
 * Q10. Run a task with a Runnable lambda
 * Practice the problem with a small runnable example.
 */
package Lambda;

public class LambdaRunnable {
    // Express a single operation using a functional interface and lambda.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Runnable task = () -> System.out.println("Lambda task executed");
        task.run();
    }
}
