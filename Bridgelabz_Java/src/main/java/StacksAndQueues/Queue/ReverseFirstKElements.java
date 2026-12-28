/*
 * Q4. Reverse first k elements of a queue
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class ReverseFirstKElements {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Queue < Integer > q = new java.util.ArrayDeque <> (java.util.Arrays.asList(1, 2, 3, 4, 5));
        int k = 3;
        java.util.Deque < Integer > stack = new java.util.ArrayDeque <> ();
        for(int i = 0; i < k; i++) stack.push(q.remove());
        while(! stack.isEmpty()) q.add(stack.pop());
        for(int i = 0; i < q.size() - k; i++) q.add(q.remove());
        System.out.println(q);
    }
}
