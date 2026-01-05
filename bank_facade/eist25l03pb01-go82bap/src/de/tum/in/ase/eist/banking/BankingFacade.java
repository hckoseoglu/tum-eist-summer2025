package de.tum.in.ase.eist.banking;
import de.tum.in.ase.eist.Client;

//TODO 1 Implement all the public methods from the classes TransactionController and BankAccountController

public class BankingFacade {
  private TransactionController transactionController;
  private BankAccountController bankAccountController;
  public BankingFacade() {
    transactionController = new TransactionController();
    bankAccountController = new BankAccountController();
  }

  public void depositCash(Client client, String msg,double amount) {
    transactionController.depositCash(client, amount);
  }

  public void withdrawCash(Client client, String msg, double amount) {
    transactionController.withdrawCash(client, amount);
  }

  public void openBankAccount(Client client) {
    bankAccountController.openBankAccount(client);
  }

  public boolean authenticate(Client client, String pinCode) {
    return bankAccountController.authenticate(client, pinCode);
  }


}
