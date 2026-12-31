package Practice.core1.immutableclass;

import java.util.Arrays;

// 1. Make the class final so it cannot be extended/overridden
public final class EmployeeRecord {

	// 2. Make all fields private and final
	private final int empId;
	private final String name;
	private final String[] skills; // Mutable object field

	// 3. Initialize fields via constructor with defensive copy for mutable objects
	public EmployeeRecord(int empId, String name, String[] skills) {
		this.empId = empId;
		this.name = name;

		// Defensive copy: create a brand-new array instead of storing the caller's
		// reference
		if (skills != null) {
			this.skills = new String[skills.length];
			for (int i = 0; i < skills.length; i++) {
				this.skills[i] = skills[i];
			}
		} else {
			this.skills = null;
		}
	}

	// 4. Provide only getters (NO setters)
	public int getEmpId() {
		return empId;
	}

	public String getName() {
		return name;
	}

	// 5. Return a defensive copy of mutable fields so callers cannot alter internal
	// data
	public String[] getSkills() {
		if (this.skills == null) {
			return null;
		}
		String[] copy = new String[this.skills.length];
		for (int i = 0; i < this.skills.length; i++) {
			copy[i] = this.skills[i];
		}
		return copy;
	}

	@Override
	public String toString() {
		return "EmployeeRecord [empId=" + empId + ", name=" + name + ", skills=" + Arrays.toString(skills) + "]";
	}
}