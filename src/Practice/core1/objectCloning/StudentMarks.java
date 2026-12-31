package Practice.core1.objectCloning;

import java.util.Arrays;

public class StudentMarks {
	private String name;
	private int[] marks;

	// 1. Parameterized Constructor
	public StudentMarks(String name, int[] marks) {
		this.name = name;
		this.marks = marks;
	}

	// 2. Shallow Copy Constructor (copies array reference only)
	public StudentMarks(StudentMarks other, boolean isDeepCopy) {
		this.name = other.name;

		if (!isDeepCopy) {
			// SHALLOW COPY: both objects share the exact same array reference
			this.marks = other.marks;
		} else {
			// DEEP COPY: allocates a new array and copies elements individually
			if (other.marks != null) {
				this.marks = new int[other.marks.length];
				for (int i = 0; i < other.marks.length; i++) {
					this.marks[i] = other.marks[i];
				}
			}
		}
	}

	public void updateMark(int index, int newMark) {
		if (marks != null && index >= 0 && index < marks.length) {
			this.marks[index] = newMark;
		}
	}

	@Override
	public String toString() {
		return name + " -> Marks: " + Arrays.toString(marks);
	}
}