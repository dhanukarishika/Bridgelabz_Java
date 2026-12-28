/*
 * Q8. Find common elements in two lists
 * Practice the problem with a small runnable example.
 */
package Collections.List;

public class CommonElements {
    // Apply a list operation while preserving the required element order.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.List < Integer > a = java.util.Arrays.asList(1, 2, 3), b = java.util.Arrays.asList(2, 3, 4);
        java.util.List < Integer > common = new java.util.ArrayList <> (a);
        common.retainAll(b);
        System.out.println(common);
    }
}
