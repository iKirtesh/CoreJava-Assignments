package BankProject.com.Bank.validations;

import BankProject.com.Bank.core.BankAccount;
import BankProject.com.Bank.core.CurrentAccount;
import BankProject.com.Bank.core.SavingAccount;
import BankProject.com.exceptions.EqualAccountNumberException;
import BankProject.com.exceptions.NegativeBalanceException;

import java.util.Map;

public class BankValidations {
    public static final double MIN_BAL;
    
    static {
        MIN_BAL = 0;
    }

    public static BankAccount validateSavingAccount(int accNo, double bal, String name, String mobNum,
													double interestRate, Map<Integer, BankAccount> Bank) throws EqualAccountNumberException {
        checkEqualAccountNumber(Bank, accNo);
        return new SavingAccount(accNo, bal, name, mobNum, interestRate);
    }

    public static BankAccount validateCurrentAccount(int accNo, double bal, String name, String mobNum,
            double overDraftLimit, Map<Integer, BankAccount> Bank) throws EqualAccountNumberException {
        checkEqualAccountNumber(Bank, accNo);
        return new CurrentAccount(accNo, bal, name, mobNum, overDraftLimit);
    }

    public static void CheckBal(double bal) throws NegativeBalanceException {
        if (bal <= MIN_BAL)
            throw new NegativeBalanceException("Your balance is under limit.");
    }

    public static void checkEqualAccountNumber(Map<Integer, BankAccount> Bank, int accNo)
            throws EqualAccountNumberException {
        if (Bank.containsKey(accNo))
            throw new EqualAccountNumberException(
                    "Account number already exists, please enter a different Account number");
    }
}
