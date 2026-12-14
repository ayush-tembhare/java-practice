package Practice.exceptionHandling;

public class Test {
	public static void main(String[] args) {
		System.out.println("main started ");

		Test.m1();
		System.out.println("main ended ");
	}

	public static void m1() {
		System.out.println(10 / 0);
		System.out.println("done");
		System.out.println("Normal");
	}
}
