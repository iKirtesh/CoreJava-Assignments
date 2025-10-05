package Day_08.bank.validation;

import Day_08.bank.core.BankAccount;
import Day_08.bank.exception.DuplicateAccountException;

public class AccountValidator {
    public static void validateAccountNumber(BankAccount[] accounts, BankAccount newAccount) 
            throws DuplicateAccountException {
        if (accounts == null || newAccount == null) {
            return;
        }
        
        for (BankAccount account : accounts) {
            if (account != null && account.equals(newAccount)) {
                throw new DuplicateAccountException(
                    String.format("Account number %d already exists!", newAccount.getAccNo()));
            }
        }
    }
}
