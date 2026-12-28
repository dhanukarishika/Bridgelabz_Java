/*
 * Q4. Create a thread with Runnable
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class RunnableExample {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        Runnable task = () -> System.out.println("Running in " + Thread.currentThread().getName());
        Thread worker = new Thread(task);
        worker.start();
        worker.join();
    }
}
