/*
 * Q7. Use Override to specialize a method
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class OverrideAnnotationDemo {
    // Demonstrate how Java annotation metadata is declared or inspected.
    static class Animal {
        String sound() {
            return "unknown";
        }
    }
    static class Dog extends Animal {
        @Override String sound() {
            return "woof";
        }
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        System.out.println(new Dog().sound());
    }
}
