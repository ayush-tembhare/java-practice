package Practice.Abstraction;

public class TestPayment {
	public static void main(String[] args) {
		Payment upi1 = new GooglePay();
		Payment upi2 = new PhonePe();

		upi1.doPayment();
		upi2.doPayment();
	}

}
