package essos.freecities.braavos;

import java.util.List;

public class AllowTrusted implements LoanPolicy {

    /* Chapter 4 */
    // TODO: Question 7
    //   - Uncomment authorize() method before starting
    //   - Implement the following methods:
    private List<String> trustedList;

    @Override
    public boolean authorize(Account account) {
        return isTrusted(account);
    }

    public AllowTrusted(List<String> trustedList) {
        this.trustedList = trustedList;
    }

    private boolean isTrusted(Account account) {
        return trustedList.contains(account.getName());
    }
}
