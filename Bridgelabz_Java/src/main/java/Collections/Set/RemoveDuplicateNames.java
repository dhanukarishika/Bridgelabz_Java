/*
 * Q8. Remove duplicate names with a LinkedHashSet
 * Practice the problem with a small runnable example.
 */
package Collections.Set;

public class RemoveDuplicateNames {
    // Use set membership to work with distinct elements.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Set < String > names = new java.util.LinkedHashSet <> (java.util.Arrays.asList("Asha", "Ravi", "Asha", "Neha"));
        System.out.println(names);
    }
}
