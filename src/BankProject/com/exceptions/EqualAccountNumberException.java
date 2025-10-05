package BankProject.com.exceptions;

public class EqualAccountNumberException extends Exception {
    public EqualAccountNumberException(String ErrorMsg) {
        super(ErrorMsg);
    }
}
