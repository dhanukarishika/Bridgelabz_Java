/*
 * Q7. Find unique characters using a set
 * Practice the problem with a small runnable example.
 */
package Collections.Set;

public class UniqueCharacters {
    // Use set membership to work with distinct elements.
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        java.util.Set < Character > unique = new java.util.LinkedHashSet <> ();
        for(char c : "collection".toCharArray()) unique.add(c);
        System.out.println(unique);
    }
}
