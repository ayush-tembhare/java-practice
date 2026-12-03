package Practice.Abstraction;

public class CardPayment implements Bank {

	@Override
	public void doPayment() {
		System.out.println("Payment using Card");

	}

}
