/*
 * Question: Determine whether a given integer is even or odd.
 * Input: 8, 7
 * Expected output: Even, Odd
 */
package TDD;

public class EvenOdd {
    // Check evenness using the remainder operator.
    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    // Return a readable result for the supplied number.
    public String check(int number) {
        return isEven(number) ? "Even" : "Odd";
    }
}
