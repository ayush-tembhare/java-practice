package Practice.core1.singleton;

public class DatabaseConnection {
	// 1. Private static variable to hold the single instance
	private static DatabaseConnection instance;

	// 2. Private constructor so no other class can use 'new DatabaseConnection()'
	private DatabaseConnection() {
		System.out.println("Database Connected! (Constructor called once)");
	}

	// 3. Public static method to return the single instance
	public static DatabaseConnection getInstance() {
		if (instance == null) {
			instance = new DatabaseConnection(); // Created only on the first call
		}
		return instance;
	}

	public void query(String sql) {
		System.out.println("Executing: " + sql);
	}

}
