/*
 * Q8. Remove adjacent duplicate characters with a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class RemoveAdjacentDuplicates {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Deque < Character > stack = new java.util.ArrayDeque <> ();
        for(char c : "abbaca".toCharArray()) {
            if(! stack.isEmpty() && stack.peek() == c) stack.pop();
            else stack.push(c);
        }
        StringBuilder result = new StringBuilder();
        while(! stack.isEmpty()) result.append(stack.pop());
        System.out.println(result.reverse());
    }
}
