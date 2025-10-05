package Day_11.banking;

import java.util.ArrayList;
import java.util.List;

public class BankingServiceImpl implements BankingService {
    private List<BankAccount> accounts;

    public BankingServiceImpl() {
        accounts = new ArrayList<>();
    }

    @Override
    public void openSavingAccount(int accNo, String name, double balance) throws BankingException {
        BankAccount newAcc = new BankAccount(accNo, name, balance, AccountType.SAVING);
        BankingValidations.validate(accounts, newAcc);
        accounts.add(newAcc);
        System.out.println("Saving Account Opened Successfully: " + newAcc);
    }

    @Override
    public void openCurrentAccount(int accNo, String name, double balance) throws BankingException {
        BankAccount newAcc = new BankAccount(accNo, name, balance, AccountType.CURRENT);
        BankingValidations.validate(accounts, newAcc);
        accounts.add(newAcc);
        System.out.println("Current Account Opened Successfully: " + newAcc);
    }

    @Override
    public void displayAccounts() {
        System.out.println("\nAll Accounts:");
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }
}
