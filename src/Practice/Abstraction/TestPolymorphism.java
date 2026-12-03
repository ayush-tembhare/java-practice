package Practice.Abstraction;

public class TestPolymorphism {
	public static void main(String[] args) {
		Shape s; // Parent abstract reference

		s = new Circle(); // Runtime object is Circle
		s.draw(); // Calls Circle's draw() at runtime

		s = new Rectangle(); // Runtime object is Rectangle
		s.draw(); // Calls Rectangle's draw() at runtime
	}
}