package Practice.core1.customException;

public class TestCustomException {
	public static void main(String[] args) {
		BankAccount account = new BankAccount(5000.0);

		try {
			account.withdraw(-2000.0);
			account.withdraw(4000.0);// Throws InsufficientBalanceException
		} catch (InsufficientBalanceException |

				IllegalArgumentException e) {
			System.out.println("Transaction Error: " + e.getMessage());
		} finally {
			System.out.println("Transaction session closed.");
		}
	}
}
