/*
 * Q7. Find the first non-repeating character in a stream
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class FirstNonRepeatingInStream {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String text = "aabc";
        java.util.Queue < Character > q = new java.util.ArrayDeque <> ();
        int[] frequency = new int[256];
        for(char c : text.toCharArray()) {
            frequency[c]++;
            q.add(c);
            while(! q.isEmpty() && frequency[q.peek()] > 1) q.remove();
            System.out.println(q.isEmpty() ? "-1" : q.peek());
        }
    }
}
