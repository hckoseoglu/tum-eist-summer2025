package essos.freecities.braavos;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestAccount {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account("Tywin Lannister");
    }

    @AfterEach
    public void tearDown() {
        this.account = null;
    }

    @Test
    void testGetName() {
        // Dummy test - Not graded - Shown for completeness of the test coverage
        assertTrue(true);
    }

    /* Chapter 1 */
    // TODO: Question 1
    //   - Implement the following test methods:
    @Test
    void testBalanceZero() {
        account = new Account("");
        assertEquals(0, account.getBalance());
    }

    @Test
    void testBalanceNonZero() {
        account = new Account("");
        account.setBalance(1);
        assertTrue(account.getBalance() > 0);
    }
}
