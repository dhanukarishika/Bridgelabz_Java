/*
 * Q4. Find next greater elements using a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class NextGreaterElement {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        int[] a = {
            4, 5, 2, 10
        }, ans = new int[a.length];
        java.util.Arrays.fill(ans, - 1);
        java.util.Deque < Integer > stack = new java.util.ArrayDeque <> ();
        for(int i = 0; i < a.length; i++) {
            while(! stack.isEmpty() && a[stack.peek()] < a[i]) ans[stack.pop()] = a[i];
            stack.push(i);
        }
        System.out.println(java.util.Arrays.toString(ans));
    }
}
