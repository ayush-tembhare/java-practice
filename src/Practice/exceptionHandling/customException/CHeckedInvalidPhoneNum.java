package Practice.exceptionHandling.customException;

public class CHeckedInvalidPhoneNum extends Exception {
	public CHeckedInvalidPhoneNum(String message) {
		super(message);
	}

}
