package Day_11.banking;

public interface BankingService {
    void openSavingAccount(int accNo, String name, double balance) throws BankingException;
    void openCurrentAccount(int accNo, String name, double balance) throws BankingException;
    void displayAccounts();
}
