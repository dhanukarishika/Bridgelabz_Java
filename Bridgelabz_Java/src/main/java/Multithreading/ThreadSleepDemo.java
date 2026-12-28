/*
 * Q8. Demonstrate Thread.sleep safely
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class ThreadSleepDemo {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(30);
                System.out.println("Awake");
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.start();
        worker.join();
    }
}
