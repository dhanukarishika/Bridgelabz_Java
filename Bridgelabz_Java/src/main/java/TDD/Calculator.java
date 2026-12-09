/*
 * Question: Implement basic arithmetic operations using a calculator.
 * Input: add(10, 5), subtract(10, 5), multiply(10, 5), divide(10, 5)
 * Expected output: 15, 5, 50, 2
 */
package TDD;

public class Calculator {
    // Return the sum of two integers.
    public int add(int first, int second) {
        return first + second;
    }

    // Return the difference between two integers.
    public int subtract(int first, int second) {
        return first - second;
    }

    // Return the product of two integers.
    public int multiply(int first, int second) {
        return first * second;
    }

    // Perform integer division; reject division by zero.
    public int divide(int first, int second) {
        if (second == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return first / second;
    }
}
