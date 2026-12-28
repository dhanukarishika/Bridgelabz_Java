/*
 * Q9. Find elements in one set but not another
 * Practice the problem with a small runnable example.
 */
package Collections.Set;

public class SetDifference {
    // Use set membership to work with distinct elements.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Set < Integer > a = new java.util.HashSet <> (java.util.Arrays.asList(1, 2, 3));
        a.removeAll(java.util.Arrays.asList(2, 4));
        System.out.println(a);
    }
}
