/*
 * Q10. Implement a queue with two stacks
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class QueueWithTwoStacks {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Deque < Integer > in = new java.util.ArrayDeque <> (), out = new java.util.ArrayDeque <> ();
        in.push(10);
        in.push(20);
        while(! in.isEmpty()) out.push(in.pop());
        System.out.println("Front: " + out.pop());
    }
}
