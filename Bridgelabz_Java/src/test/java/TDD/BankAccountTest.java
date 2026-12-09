/*
 * Question: Test deposits and withdrawals with balance validation.
 * Input: deposit 100, withdraw 40
 * Expected output: 60
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    // Verify a valid deposit followed by a valid withdrawal.
    @Test
    void normalCase() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        account.withdraw(40);
        assertEquals(60, account.getBalance());
    }

    // Verify invalid withdrawals are rejected.
    @Test
    void boundaryCase() {
        BankAccount account = new BankAccount();
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(1));
    }
}
