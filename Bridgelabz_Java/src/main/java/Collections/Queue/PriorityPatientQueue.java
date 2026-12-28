/*
 * Q9. Serve patients by priority
 * Practice the problem with a small runnable example.
 */
package Collections.Queue;

public class PriorityPatientQueue {
    // Process elements using queue ordering or a deque.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.PriorityQueue < Integer > severity = new java.util.PriorityQueue <> (java.util.Collections.reverseOrder());
        severity.addAll(java.util.Arrays.asList(2, 5, 3));
        while(! severity.isEmpty()) System.out.println("Treat severity " + severity.remove());
    }
}
