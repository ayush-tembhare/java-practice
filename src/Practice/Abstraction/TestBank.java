package Practice.Abstraction;

public class TestBank {
	public static void main(String[] args) {
		Bank upi1 = new UpiPayment();
		Bank card1 = new CardPayment();

		upi1.doPayment();
		card1.doPayment();
	}

}
