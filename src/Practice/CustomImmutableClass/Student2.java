package Practice.CustomImmutableClass;

// rule 1,2 and 3 only 
public final class Student2 {
	private final int id;
	private final String name;

	public Student2(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

}
