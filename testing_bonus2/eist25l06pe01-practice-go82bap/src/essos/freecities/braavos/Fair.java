package essos.freecities.braavos;

public class Fair implements LoanPolicy {

    /* Chapter 3 */
    // TODO: Question 6
    //   - Uncomment authorize() method before starting
    //   - Implement the following methods:
    @Override
    public boolean authorize(Account account) {
        return isLoanEligible(account);
    }

    private boolean isLoanEligible(Account account) {
        return account.getBalance() + account.getLoanAllowance() > 0;
    }
}
