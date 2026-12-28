/*
 * Q6. Run tasks with an executor service
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class ExecutorServiceExample {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newFixedThreadPool(2);
        try {
            java.util.concurrent.Future < String > result = pool.submit(() -> "Task done");
            System.out.println(result.get());
        } finally {
            pool.shutdown();
        }
    }
}
