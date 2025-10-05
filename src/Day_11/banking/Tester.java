package Day_11.banking;

public class Tester {
	public static void main(String[] args) {
		try {
			BankingService service = new BankingServiceImpl();

			service.openSavingAccount(101, "Kirtesh", 2000);
			service.openCurrentAccount(102, "Raj", 500);
			service.openSavingAccount(103, "Amit", 800); // should throw exception

			service.displayAccounts();

		} catch (BankingException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}}


