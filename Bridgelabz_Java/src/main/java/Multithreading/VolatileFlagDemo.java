/*
 * Q9. Stop a worker with a volatile flag
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class VolatileFlagDemo {
    // Run a small concurrency example and observe thread coordination.
    static class StopFlag {
        volatile boolean running = true;
    }
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        StopFlag flag = new StopFlag();
        Thread worker = new Thread(() -> {
            while(flag.running) {
                Thread.yield();
            }
            System.out.println("Stopped");
        });
        worker.start();
        flag.running = false;
        worker.join();
    }
}
