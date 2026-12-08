package Practice.mock;

public class Operations extends ArithematicAbstraction {

	@Override
	public void sum(int n1, int n2) {
		int n3 = n1 + n2;
		System.out.println("Sum is" + " " + n3);

	}

	@Override
	public void minus(int n1, int n2) {
		int n3 = n1 - n2;
		System.out.println("minus is" + " " + n3);

	}

	@Override
	public void multiply(int n1, int n2) {
		int n3 = n1 * n2;
		System.out.println("multiplication is  is" + " " + n3);

	}

	@Override
	public void division(int n1, int n2) {
		int n3 = n1 / n2;
		System.out.println("division is" + " " + n3);

	}

}
