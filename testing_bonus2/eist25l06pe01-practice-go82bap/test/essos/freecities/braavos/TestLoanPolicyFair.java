package essos.freecities.braavos;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLoanPolicyFair {

    private IronBank bank;
    private Account account;
    private LoanPolicy loanPolicy;

    @BeforeEach
    public void setUp() {
        this.bank = new IronBank();
        // TODO: initialize test account with non-zero loanAllowance
        this.account = new Account("Tywin Lannister", 12);
        // TODO: initialize loanPolicy
        loanPolicy = new Fair();
        // this.loanPolicy = ... ;
        // TODO: configure bank with loanPolicy
        this.bank.configureLoanPolicy(loanPolicy);
        // this.bank.configureLoanPolicy( ... );
    }

    @AfterEach
    public void tearDown() {
        this.bank = null;
        this.account = null;
        this.loanPolicy = null;
    }

    /* Chapter 3 */
    // TODO: Question 6
    //   - Initialize and Configure the loan policy in the setup() method
    //   - Change the setup() method to initialize the test account with a loanAllowance non-zero value
    //   - Add and Implement the relevant test methods below:
    //   Note: be sure to use borrowWithLoanPolicy() in the test methods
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
        assertFalse(bank.isLoanEligibleWithLoanPolicy(account));
        assertThrows(Exception.class, () -> {
            bank.borrowWithLoanPolicy(name, 12);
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
        assertTrue(bank.isLoanEligibleWithLoanPolicy(account));
        long requested = 9;
        assertTrue(requested < account.getBalance() + account.getLoanAllowance());
        long returned = -1;
        try {
            returned = bank.borrowWithLoanPolicy(name, requested);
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
        assertTrue(bank.isLoanEligibleWithLoanPolicy(account));
        long requested = 11;
        assertTrue(requested >= account.getBalance() + account.getLoanAllowance());
        long returned = -1;
        try {
            returned = bank.borrowWithLoanPolicy(name, requested);
        } catch (Exception e) {
            assertTrue(0 > 1);
        }
        assertEquals(returned, firstBalance + account.getLoanAllowance());
        long finalBalance = account.getBalance();
        assertEquals(-account.getLoanAllowance(), finalBalance);
        assertTrue(account.getBalance() + account.getLoanAllowance() >= 0);
    }
}
