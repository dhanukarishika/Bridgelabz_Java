/*
 * Q3. Validate balanced parentheses using a stack
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Stack;

public class BalancedParentheses {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        String s = "{[()]}";
        java.util.Deque < Character > stack = new java.util.ArrayDeque <> ();
        boolean valid = true;
        for(char c : s.toCharArray()) {
            if(c == '(' || c == '[' || c == '{') stack.push(c);
            else if(c == ')' || c == ']' || c == '}') {
                if(stack.isEmpty()) {
                    valid = false;
                    break;
                }
                char top = stack.pop();
                if((c == ')' && top != '(') || (c == ']' && top != '[') || (c == '}' && top != '{')) {
                    valid = false;
                    break;
                }
            }
        }
        System.out.println(valid && stack.isEmpty());
    }
}
