/*
 * Question: Test whether an integer is prime.
 * Input: 13, 12
 * Expected output: true, false
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimeNumberTest {
    // Verify a prime number and a composite number.
    @Test
    void normalCase() {
        PrimeNumber checker = new PrimeNumber();
        assertTrue(checker.isPrime(13));
        assertFalse(checker.isPrime(12));
    }

    // Values below two are not prime.
    @Test
    void boundaryCase() {
        assertFalse(new PrimeNumber().isPrime(1));
    }
}
