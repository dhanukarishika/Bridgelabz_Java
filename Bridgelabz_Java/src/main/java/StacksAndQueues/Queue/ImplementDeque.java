/*
 * Q8. Demonstrate double-ended queue operations
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class ImplementDeque {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Deque < String > deque = new java.util.ArrayDeque <> ();
        deque.addFirst("middle");
        deque.addFirst("front");
        deque.addLast("back");
        System.out.println(deque.removeFirst());
        System.out.println(deque.removeLast());
    }
}
