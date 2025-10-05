package Day_13.banking.utils;

import java.util.List;
import Day_13.banking.core.*;
import Day_13.banking.custom_exceptions.BankingException;

public class BankingValidations {
    public static final double MIN_BALANCE = 1000;

    public static void validate(List<BankAccount> accounts, BankAccount newAcc) throws BankingException {
        if (accounts.contains(newAcc))
            throw new BankingException("Duplicate Account Number: " + newAcc.getAccountNo());

        if (newAcc.getAccountType() == AccountType.SAVING && newAcc.getBalance() < MIN_BALANCE)
            throw new BankingException("Saving Account requires minimum balance of " + MIN_BALANCE);
    }
}
