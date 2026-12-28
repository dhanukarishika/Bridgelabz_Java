/*
 * Q6. Find second largest distinct list element
 * Practice the problem with a small runnable example.
 */
package Collections.List;

public class SecondLargestElement {
    // Apply a list operation while preserving the required element order.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.TreeSet < Integer > sorted = new java.util.TreeSet <> (java.util.Arrays.asList(10, 20, 30, 40, 40));
        if(sorted.size() < 2) throw new IllegalArgumentException("Two distinct values required");
        sorted.pollLast();
        System.out.println(sorted.last());
    }
}
