/*
 * Q5. Evaluate a postfix expression
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class EvaluatePostfix {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String expression = "5 3 + 2 *";
        java.util.Deque < Integer > stack = new java.util.ArrayDeque <> ();
        for(String token : expression.split(" ")) {
            if(token.matches("-?\\d+")) stack.push(Integer.parseInt(token));
            else {
                int b = stack.pop(), a = stack.pop();
                stack.push(token.equals("+") ? a + b : token.equals("*") ? a * b : a - b);
            }
        }
        System.out.println(stack.pop());
    }
}
