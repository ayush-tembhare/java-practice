package Practice.exceptionHandling.customException;

public class InvalidPhoneNum extends RuntimeException {
	public InvalidPhoneNum(String message) {
		super(message);
	}

}
