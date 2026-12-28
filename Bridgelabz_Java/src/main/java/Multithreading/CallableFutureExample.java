/*
 * Q7. Get a result using Callable and Future
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class CallableFutureExample {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newSingleThreadExecutor();
        try {
            java.util.concurrent.Callable < Integer > task = () -> 6 * 7;
            System.out.println(pool.submit(task).get());
        } finally {
            pool.shutdown();
        }
    }
}
