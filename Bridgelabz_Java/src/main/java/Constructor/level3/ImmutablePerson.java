/*
 * Q5. Build an immutable class using a constructor
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class ImmutablePerson {
    // Initialize object state through constructors and show the result.
    private final String name;
    private final int age;
    ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    String describe() {
        return name + " (" + age + ")";
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new ImmutablePerson("Mira", 22).describe());
    }
}
