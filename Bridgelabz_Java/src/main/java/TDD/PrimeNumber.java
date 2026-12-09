/*
 * Question: Check whether a positive integer is a prime number.
 * Input: 13, 12
 * Expected output: true, false
 */
package TDD;

public class PrimeNumber {
    // A prime has exactly two positive divisors: 1 and itself.
    public boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        // Testing factors up to the square root is sufficient.
        for (int factor = 2; factor <= number / factor; factor++) {
            if (number % factor == 0) {
                return false;
            }
        }
        return true;
    }
}
