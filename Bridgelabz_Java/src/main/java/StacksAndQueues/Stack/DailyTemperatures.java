/*
 * Q9. Find warmer days using a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class DailyTemperatures {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] t = {
            73, 74, 75, 71, 69, 72
        }, answer = new int[t.length];
        java.util.Deque < Integer > stack = new java.util.ArrayDeque <> ();
        for(int i = 0; i < t.length; i++) {
            while(! stack.isEmpty() && t[i] > t[stack.peek()]) {
                int previous = stack.pop();
                answer[previous] = i - previous;
            }
            stack.push(i);
        }
        System.out.println(java.util.Arrays.toString(answer));
    }
}
