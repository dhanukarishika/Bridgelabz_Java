/*
 * Q6. Generate binary values using a queue
 * Practice the problem with a small runnable example.
 */
package StacksAndQueues.Queue;

public class GenerateBinaryStrings {
    // Use stack or queue ordering to process the sample data.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Queue < String > q = new java.util.ArrayDeque <> ();
        q.add("1");
        for(int i = 0; i < 6; i++) {
            String value = q.remove();
            System.out.println(value);
            q.add(value + "0");
            q.add(value + "1");
        }
    }
}
