package Practice.CustomImmutableClass;

import java.util.ArrayList;
import java.util.List;

//1. Declare the class as final
public final class Student {
	// 2. Make all fields private and final
	private final int id;
	private final String name;
	private final List<String> courses; // Mutable object

	// 4. Initialize fields via constructor with deep copy for mutable objects
	public Student(int id, String name, List<String> courses) {
		this.id = id;
		this.name = name;

		// Perform deep copy so external changes to the list don't affect this class
		this.courses = new ArrayList<>(courses);
	}

	// 3. Only provide getters (NO setters)
	public int getId() {
		return id;
	}

	public String getName() {
		return name; // String is already immutable, safe to return directly
	}

	// 5. Return a copy of mutable objects in getters
	public List<String> getCourses() {
		return new ArrayList<>(this.courses);
	}

	public static void main(String[] args) {

		List<String> list = new ArrayList<>();
		list.add("Java");

		Student s = new Student(101, "Rahul", list);

// Without deep copy, these would break immutability:
		list.add("Python"); // Modifies internal list via original reference
		s.getCourses().add("C++"); // Modifies internal list via getter reference

	}

}
