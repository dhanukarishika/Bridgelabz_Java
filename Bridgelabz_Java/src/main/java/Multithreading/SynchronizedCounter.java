/*
 * Q5. Protect a counter using synchronized
 * Practice the problem with a small runnable example.
 */
package Multithreading;

public class SynchronizedCounter {
    // Run a small concurrency example and observe thread coordination.
    static class Counter {
        private int value;
        synchronized void increment() {
            value++;
        }
        synchronized int get() {
            return value;
        }
    }
    public static void main(String[] args) throws Exception {
        // Run the example with sample input and display the result.
        Counter counter = new Counter();
        Thread a = new Thread(() -> {
            for(int i = 0; i < 1000; i++) counter.increment();
        });
        Thread b = new Thread(() -> {
            for(int i = 0; i < 1000; i++) counter.increment();
        });
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println(counter.get());
    }
}
