package Practice.core1.immutableclass;

public class TestImmutable {
	public static void main(String[] args) {
		String[] initialSkills = { "Java", "SQL" };
		EmployeeRecord emp = new EmployeeRecord(101, "Ayush", initialSkills);

		System.out.println("Original: " + emp);

		// Attempt 1: Modify the original array passed into the constructor
		initialSkills[0] = "Python";
		System.out.println("After modifying input array: " + emp);

		// Attempt 2: Modify the array returned by the getter
		String[] fetchedSkills = emp.getSkills();
		fetchedSkills[1] = "MongoDB";
		System.out.println("After modifying getter array: " + emp);
	}
}