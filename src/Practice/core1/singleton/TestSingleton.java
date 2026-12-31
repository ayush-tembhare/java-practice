package Practice.core1.singleton;

public class TestSingleton {
	public static void main(String[] args) {
		// DatabaseConnection db = new DatabaseConnection(); // Compile-time error!

		DatabaseConnection db1 = DatabaseConnection.getInstance();
		DatabaseConnection db2 = DatabaseConnection.getInstance();

		db1.query("SELECT * FROM patients");

		// Verify both variables point to the exact same object in memory
		System.out.println("Same object? " + (db1 == db2)); // true
		System.out.println(db1.hashCode());
		System.out.println(db2.hashCode()); // Identical hashCode
	}

}
