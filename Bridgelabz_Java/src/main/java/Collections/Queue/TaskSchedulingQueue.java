/*
 * Q8. Process tasks in FIFO order
 * Practice the problem with a small runnable example.
 */
package Collections.Queue;

public class TaskSchedulingQueue {
    // Process elements using queue ordering or a deque.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Queue < String > tasks = new java.util.ArrayDeque <> (java.util.Arrays.asList("Email", "Report", "Backup"));
        while(! tasks.isEmpty()) System.out.println("Completed: " + tasks.remove());
    }
}
