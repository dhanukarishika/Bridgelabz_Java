/*
 * Q9. Process tasks using a priority queue
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class PriorityQueueTasks {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.PriorityQueue < Integer > tasks = new java.util.PriorityQueue <> ();
        tasks.add(3);
        tasks.add(1);
        tasks.add(2);
        while(! tasks.isEmpty()) System.out.println("Priority " + tasks.remove());
    }
}
