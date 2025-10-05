package Day_09.bank.validation;

import Day_09.bank.core.BankAccount;
import Day_09.bank.exception.BankException;
import java.util.ArrayList;
import java.util.List;

public class BankValidation {
    private static List<BankAccount> accounts = new ArrayList<>();
    
    public static void validateNewAccount(BankAccount newAccount) throws BankException {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == newAccount.getAccountNumber()) {
                throw new BankException("Account with number " + newAccount.getAccountNumber() + " already exists!");
            }
        }
        accounts.add(newAccount);
    }
    
    public static List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts);
    }
}
