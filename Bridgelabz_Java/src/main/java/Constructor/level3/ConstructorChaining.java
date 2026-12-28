/*
 * Q7. Demonstrate this and super constructor chaining
 * Practice the problem with a small runnable example.
 */
package Constructor.level3;

public class ConstructorChaining {
    // Initialize object state through constructors and show the result.
    static class Base {
        Base(String message) {
            System.out.println(message);
        }
    }
    static class Child extends Base {
        Child() {
            super("Parent constructor first");
            System.out.println("Child constructor second");
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        new Child();
    }
}
