package Practice.Abstraction;

public class UpiPayment implements Bank {

	@Override
	public void doPayment() {
		System.out.println("Payment using UPI");

	}

}
