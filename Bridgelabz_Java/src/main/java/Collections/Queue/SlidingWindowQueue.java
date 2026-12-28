/*
 * Q10. Find window maximum with a deque
 * Practice the problem with a small runnable example.
 */
package Collections.Queue;

public class SlidingWindowQueue {
    // Process elements using queue ordering or a deque.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] values = {
            1, 3, - 1, - 3, 5, 3
        };
        int k = 3;
        java.util.Deque < Integer > indexes = new java.util.ArrayDeque <> ();
        for(int i = 0; i < values.length; i++) {
            while(! indexes.isEmpty() && indexes.peekFirst() <= i - k) indexes.removeFirst();
            while(! indexes.isEmpty() && values[indexes.peekLast()] <= values[i]) indexes.removeLast();
            indexes.addLast(i);
            if(i >= k - 1) System.out.println(values[indexes.peekFirst()]);
        }
    }
}
