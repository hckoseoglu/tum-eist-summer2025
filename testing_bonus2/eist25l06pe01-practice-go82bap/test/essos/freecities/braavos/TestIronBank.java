package essos.freecities.braavos;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestIronBank {

    private IronBank bank;
    private Account account;

    @BeforeEach
    void setUp() {
        bank = new IronBank();
        account = new Account("Tywin Lannister", 12);
    }

    @AfterEach
    public void tearDown() {
        this.bank = null;
        this.account = null;
    }

    @Test
    void testBankEmpty() {
        // Dummy test - Not graded - Shown for completeness of the test coverage
        assertTrue(true);
    }

    /* Chapter 1 */
    // TODO: Question 2
    //   - Implement the following test methods:
    @Test
    void testAddAbsent() {
        long prevSize = bank.size();
        assertDoesNotThrow(() -> {
            bank.add(account);
        });
        long newSize = bank.size();
        assertEquals(prevSize + 1, newSize);
    }

    @Test
    void testAddPresent() {
        assertDoesNotThrow(() -> {
            bank.add(account);
        });
        assertThrows(Exception.class, () -> {
            bank.add(account);
        });
    }

    /* Chapter 2 */
    // TODO: Question 4
    //   - Change the setup() method to initialize the test account with a non-zero loanAllowance value
    //   - Implement the following test methods:
    @Test
    void testIsLoanEligible() {
        assertTrue(bank.isLoanEligible(account));
    }

    @Test
    void testIsNotLoanEligible() {
        account.setBalance(-12);
        assertFalse(bank.isLoanEligible(account));
    }

    // TODO: Question 5
    //   - Implement the following test methods:
    @Test
    public void testBorrowNotInIronBank() {
        assertThrows(Exception.class, () -> {
            bank.borrow("asd", 11);
        });
    }

    @Test
    public void testBorrowNotLoanEligible() {
        String name = "Tywin Lannister";
        assertDoesNotThrow(() -> {
            bank.add(account);
        });
        assertTrue(bank.contains(name));
        account.setBalance(-12);
        assertFalse(bank.isLoanEligible(account));
        assertThrows(Exception.class, () -> {
            bank.borrow(name, 12);
        });
        assertTrue(account.getBalance() + account.getLoanAllowance() >= 0);
    }

    @Test
    public void testBorrowProperAmount() {
        String name = "Tywin Lannister";
        assertDoesNotThrow(() -> {
            bank.add(account);
        });
        assertTrue(bank.contains(name));
        account.setBalance(-2);
        long firstBalance = account.getBalance();
        assertTrue(bank.isLoanEligible(account));
        long requested = 9;
        assertTrue(requested < account.getBalance() + account.getLoanAllowance());
        long returned = -1;
        try {
            returned = bank.borrow(name, requested);
        } catch (Exception e) {
            assertTrue(0 > 1);
        }
        assertEquals(requested, returned);
        long finalBalance = account.getBalance();
        assertEquals(firstBalance - requested, finalBalance);
        assertTrue(account.getBalance() + account.getLoanAllowance() >= 0);
    }

    @Test
    public void testBorrowProperAmountLessThanAmount() {
        String name = "Tywin Lannister";
        assertDoesNotThrow(() -> {
            bank.add(account);
        });
        assertTrue(bank.contains(name));
        account.setBalance(-2);
        long firstBalance = account.getBalance();
        assertTrue(bank.isLoanEligible(account));
        long requested = 11;
        assertTrue(requested >= account.getBalance() + account.getLoanAllowance());
        long returned = -1;
        try {
            returned = bank.borrow(name, requested);
        } catch (Exception e) {
            assertTrue(0 > 1);
        }
        assertEquals(returned, firstBalance + account.getLoanAllowance());
        long finalBalance = account.getBalance();
        assertEquals(-account.getLoanAllowance(), finalBalance);
        assertTrue(account.getBalance() + account.getLoanAllowance() >= 0);
    }
}
