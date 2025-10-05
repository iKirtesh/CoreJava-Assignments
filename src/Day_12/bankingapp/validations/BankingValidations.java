package Day_12.bankingapp.validations;

import Day_12.bankingapp.core.*;
import Day_12.bankingapp.exceptions.BankingException;
import java.util.List;

public class BankingValidations {
    public static final double MIN_BALANCE = 1000;
    public static final double INTEREST_RATE = 0.04; // 4%

    // Find account by number
    public static BankAccount findAccountByNo(List<BankAccount> accounts, int accNo) throws BankingException {
        return accounts.stream()
                      .filter(a -> a.getAccountNo() == accNo)
                      .findFirst()
                      .orElseThrow(() -> new BankingException("Account not found: " + accNo));
    }

    // Validate before adding
    public static void validateNewAccount(List<BankAccount> accounts, BankAccount newAcc) throws BankingException {
        if (accounts.contains(newAcc)) {
            throw new BankingException("Duplicate Account No: " + newAcc.getAccountNo());
        }
        if (newAcc.getAccountType() == AccountType.SAVING && newAcc.getBalance() < MIN_BALANCE) {
            throw new BankingException("Saving Account requires minimum balance of " + MIN_BALANCE);
        }
    }
}
