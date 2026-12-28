/*
 * Q10. Check a sequence palindrome using a queue
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class QueuePalindrome {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String value = "level";
        java.util.Queue < Character > queue = new java.util.ArrayDeque <> ();
        java.util.Deque < Character > stack = new java.util.ArrayDeque <> ();
        for(char c : value.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }
        boolean same = true;
        while(! queue.isEmpty()) if(! queue.remove().equals(stack.pop())) same = false;
        System.out.println(same);
    }
}
