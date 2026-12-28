/*
 * Q6. Interleave two halves of a queue
 * Practice the problem with a small runnable example.
 */
package Collections.Queue;

public class QueueInterleaving {
    // Process elements using queue ordering or a deque.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Queue < Integer > q = new java.util.ArrayDeque <> (java.util.Arrays.asList(1, 2, 3, 4, 5, 6));
        int half = q.size() / 2;
        java.util.Queue < Integer > first = new java.util.ArrayDeque <> ();
        for(int i = 0; i < half; i++) first.add(q.remove());
        while(! first.isEmpty()) {
            q.add(first.remove());
            q.add(q.remove());
        }
        System.out.println(q);
    }
}
