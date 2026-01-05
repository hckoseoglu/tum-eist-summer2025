package essos.freecities.braavos;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLoanPolicyAllowTrusted {

    static final private List<String> TRUSTED_NAMES
            = List.of("Castle Black", "Casterly Rock");

    private IronBank bank;
    private Account untrustedAccount;
    private Account trustedAccount;
    private LoanPolicy loanPolicy;

    @BeforeEach
    public void setUp() {
        this.bank = new IronBank();
        // TODO: initialize test account with non-zero loanAllowance
        this.untrustedAccount = new Account("The Iron Throne");
        this.trustedAccount = new Account("Castle Black");
        // TODO: initialize loanPolicy
        loanPolicy = new AllowTrusted(TRUSTED_NAMES);
        // this.loanPolicy = ... ;
        // TODO: configure bank with loanPolicy
        // this.bank.configureLoanPolicy( ... );
        bank.configureLoanPolicy(loanPolicy);
    }

    @AfterEach
    public void tearDown() {
        this.bank = null;
        this.untrustedAccount = null;
        this.trustedAccount = null;
        this.loanPolicy = null;
    }

    /* Chapter 4 */
    // TODO: Question 7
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
        String name = untrustedAccount.getName();
        assertDoesNotThrow(() -> {
            bank.add(untrustedAccount);
        });
        assertTrue(bank.contains(name));
        untrustedAccount.setBalance(-12);
        assertFalse(bank.isLoanEligibleWithLoanPolicy(untrustedAccount));
        assertThrows(Exception.class, () -> {
            bank.borrowWithLoanPolicy(name, 12);
        });

    }

    @Test
    public void testBorrowProperAmount() {
        String name = trustedAccount.getName();
        assertDoesNotThrow(() -> {
            bank.add(trustedAccount);
        });
        assertTrue(bank.contains(name));
        assertDoesNotThrow(() -> {
            bank.borrowWithLoanPolicy(name, 10);
        });
    }

    @Test
    public void testBorrowProperAmountLessThanAmount() {
        String name = trustedAccount.getName();
        assertDoesNotThrow(() -> {
            bank.add(trustedAccount);
        });
        assertTrue(bank.contains(name));
        assertDoesNotThrow(() -> {
            bank.borrowWithLoanPolicy(name, 10);
        });
    }
}
