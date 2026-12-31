package Practice.core1.customException;

public class BankAccount {
	private double balance;

	public BankAccount(double initialBalance) {
		this.balance = initialBalance;
	}

	public void withdraw(double amount) throws InsufficientBalanceException {
		if (amount <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive.");
		}
		if (amount > balance) {
			throw new InsufficientBalanceException(
					"Withdrawal failed! Requested: Rs." + amount + ", Available: Rs." + balance);
		}
		balance -= amount;
		System.out.println("Withdrawn Rs." + amount + " | Remaining Balance: Rs." + balance);
	}
}