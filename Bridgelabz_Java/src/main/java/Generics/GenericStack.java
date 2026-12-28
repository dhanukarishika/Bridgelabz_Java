/*
 * Q8. Create a generic LIFO stack
 * Practice the problem with a small runnable example.
 */
package Generics;

public class GenericStack {
    // Demonstrate this operation using the relevant Java API.
    static class StackOf < T > {
        private final java.util.Deque < T > items = new java.util.ArrayDeque <> ();
        void push(T value) {
            items.push(value);
        }
        T pop() {
            return items.pop();
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        StackOf < String > stack = new StackOf <> ();
        stack.push("first");
        stack.push("second");
        System.out.println(stack.pop());
    }
}
