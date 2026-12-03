package Practice.Abstraction;

public abstract class Employee {
	String name;

	int id;

	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	public void getEmployeeName() {
		System.out.println(this.name);
	}

	public void getEmployeeId() {
		System.out.println(this.id);
	}

	public abstract void giveFeedback(String Feedback);

}
