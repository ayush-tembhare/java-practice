package Practice.Abstraction;

public class Test {
	public static void main(String[] args) {
		Car swift = new Car();
		Bike pulsar = new Bike();
		Vehicle lambo = new Car();
		Vehicle ktm = new Bike();

		swift.start();
		lambo.start();
		pulsar.start();
		ktm.start();
		
		
	}

}
