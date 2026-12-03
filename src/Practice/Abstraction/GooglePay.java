package Practice.Abstraction;

public class GooglePay implements Payment {

	@Override
	public void doPayment() {
		System.out.println("Payment using GooglePay");
	}

}
