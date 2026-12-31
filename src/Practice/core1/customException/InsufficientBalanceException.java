package Practice.core1.customException;

// Checked custom exception
public class InsufficientBalanceException extends Exception {

	public InsufficientBalanceException(String message) {
		super(message);
	}
}