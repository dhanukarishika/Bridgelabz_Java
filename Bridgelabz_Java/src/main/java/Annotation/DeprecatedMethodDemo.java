/*
 * Q6. Demonstrate the Deprecated annotation
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class DeprecatedMethodDemo {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @Deprecated static void oldMethod() {
        System.out.println("Legacy method");
    }
    static void newMethod() {
        System.out.println("Replacement method");
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        newMethod();
        System.out.println("Old method is marked deprecated");
    }
}
