package Practice.Abstraction;

public class TestEmployee extends Employee {

	public TestEmployee(String name, int id) {
		super(name, id);
	}

	public static void main(String[] args) {
		Employee E1 = new TestEmployee("Ramesh", 56);
		Employee E2 = new TestEmployee("Suresh", 85);

		E1.getEmployeeName();
		E1.getEmployeeId();
		E1.giveFeedback("Brillant");
		System.out.println();
		E2.getEmployeeName();
		E2.getEmployeeId();
		E2.giveFeedback("Average");

	}

	@Override
	public void giveFeedback(String Feedback) {
		System.out.println(Feedback);

	}

}
