/*
 * Q6. Validate fields in a parameterized constructor
 * Practice the problem with a small runnable example.
 */
package Constructor.level2;

public class LibraryMember {
    // Initialize object state through constructors and show the result.
    String name;
    LibraryMember(String name) {
        if(name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
        this.name = name;
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new LibraryMember("Asha").name);
    }
}
