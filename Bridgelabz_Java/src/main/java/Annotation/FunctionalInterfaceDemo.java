/*
 * Q10. Implement a functional interface with a lambda
 * Practice the problem with a small runnable example.
 */
package Annotation;

public class FunctionalInterfaceDemo {
    // Demonstrate how Java annotation metadata is declared or inspected.
    @FunctionalInterface interface Calculator {
        int calculate(int a, int b);
    }
    public static void main(String[] args) {
        // Run the example with sample input and display the result.
        Calculator multiply = (a, b) -> a * b;
        System.out.println(multiply.calculate(6, 7));
    }
}
