/*
 * Q3. Wait for a worker thread using join
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class ThreadJoinDemo {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        Thread worker = new Thread(() -> System.out.println("Worker completed"));
        worker.start();
        worker.join();
        System.out.println("Main resumed");
    }
}
