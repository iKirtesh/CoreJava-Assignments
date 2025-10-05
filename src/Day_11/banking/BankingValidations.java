package Day_11.banking;

import java.util.List;

public class BankingValidations {
    public static final double MIN_BALANCE = 1000;

    // Single method to validate all rules
    public static void validate(List<BankAccount> accounts, BankAccount newAcc) throws BankingException {
        // Duplicate account number check
        if (accounts.contains(newAcc)) {
            throw new BankingException("Duplicate Account Number: " + newAcc.getAccountNo());
        }

        // Minimum balance validation for saving accounts
        if (newAcc.getAccountType() == AccountType.SAVING && newAcc.getBalance() < MIN_BALANCE) {
            throw new BankingException("Saving Account requires minimum balance of " + MIN_BALANCE);
        }
    }
}
