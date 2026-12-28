/*
 * Q10. Demonstrate a daemon worker thread
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class DaemonThreadDemo {
    // Run a small concurrency example and observe thread coordination.
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        Thread daemon = new Thread(() -> System.out.println("Background helper"));
        daemon.setDaemon(true);
        daemon.start();
        daemon.join();
    }
}
