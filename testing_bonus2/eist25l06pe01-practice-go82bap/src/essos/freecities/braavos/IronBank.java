package essos.freecities.braavos;

import java.util.TreeMap;

public class IronBank {

    private TreeMap<String, Account> accountRepository; // Do not make final, structural tests will fail.
    private LoanPolicy loanPolicy;

    // Helper methods
    // Nothing TODO here, please use these helper when implementing other methods or writing unit tests
    protected long size() {
        return accountRepository.size();
    }

    protected boolean contains(String accountName) {
        return accountRepository.containsKey(accountName);
    }

    /* Chapter 1 */
    // TODO: Question 3
    //   - Implement the following methods:
    public IronBank() {
        accountRepository = new TreeMap<>();
    }

    public void add(Account account) throws Exception {
        if (accountRepository.containsKey(account.getName())) {
            throw new Exception();
        } else {
            accountRepository.put(account.getName(), account);
        }
    }

    /* Chapter 2 */
    // TODO: Question 4
    //   - Implement the following methods:
    protected boolean isLoanEligible(Account account) {
        if (account.getBalance() + account.getLoanAllowance() > 0) {
            return true;
        }
        return false;
    }

    // TODO: Question 5
    //   - Implement the following methods:
    public long borrow(String accountName, long requestedAmount) throws Exception {
        if (!contains(accountName)) {
            throw new Exception();
        }
        Account account = accountRepository.get(accountName);
        if (!isLoanEligible(account)) {
            throw new Exception();
        }
        long borrowed = requestedAmount;
        if (account.getBalance() + account.getLoanAllowance() < requestedAmount) {
            borrowed = account.getBalance() + account.getLoanAllowance();
        }
        account.setBalance(account.getBalance() - borrowed);
        return borrowed;
    }

    /* Chapter 3 */
    // TODO: Question 6
    //   - Declare new instance attributes as specified in the UML diagram.
    //   - Implement the following methods:
    public void configureLoanPolicy(LoanPolicy policy) {
        this.loanPolicy = policy;
    }

    protected boolean isLoanEligibleWithLoanPolicy(Account account) {
        return loanPolicy.authorize(account);
    }

    public long borrowWithLoanPolicy(String accountName, long requestedAmount) throws Exception {
        if (!contains(accountName)) {
            throw new Exception();
        }
        Account account = accountRepository.get(accountName);
        if (!isLoanEligibleWithLoanPolicy(account)) {
            throw new Exception();
        }
        long borrowed = requestedAmount;
        if (account.getBalance() + account.getLoanAllowance() < requestedAmount) {
            borrowed = account.getBalance() + account.getLoanAllowance();
        }
        account.setBalance(account.getBalance() - borrowed);
        return borrowed;
    }
}
