/*
 * Q7. Track minimum values in a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class MinStack {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Deque < Integer > values = new java.util.ArrayDeque <> (), mins = new java.util.ArrayDeque <> ();
        for(int n : new int[] {
            5, 3, 7, 2
        }) {
            values.push(n);
            mins.push(mins.isEmpty() ? n : Math.min(n, mins.peek()));
        }
        System.out.println("Minimum: " + mins.peek());
        values.pop();
        mins.pop();
        System.out.println("After pop: " + mins.peek());
    }
}
