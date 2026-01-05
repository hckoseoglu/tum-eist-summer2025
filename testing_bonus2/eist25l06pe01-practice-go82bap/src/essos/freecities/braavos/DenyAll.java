package essos.freecities.braavos;

public class DenyAll implements LoanPolicy {

    /* Chapter 3 */
    // TODO: Question 6
    //   - Uncomment authorize() method before starting
    //   - Implement the following methods:

    
    @Override
    public boolean authorize(Account account) {
        return false;
    }
    

    private boolean isLoanEligible(Account account) {
        return false;
    }

    
}
