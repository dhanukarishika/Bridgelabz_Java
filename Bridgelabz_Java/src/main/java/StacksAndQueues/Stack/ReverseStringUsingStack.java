/*
 * Q6. Reverse a string using a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class ReverseStringUsingStack {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Deque < Character > stack = new java.util.ArrayDeque <> ();
        for(char c : "hello".toCharArray()) stack.push(c);
        StringBuilder result = new StringBuilder();
        while(! stack.isEmpty()) result.append(stack.pop());
        System.out.println(result);
    }
}
