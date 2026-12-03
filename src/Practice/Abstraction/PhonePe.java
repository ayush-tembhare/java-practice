package Practice.Abstraction;

public class PhonePe implements Payment {

	@Override
	public void doPayment() {
		System.out.println("Payment using PhonePe");
	}

}
