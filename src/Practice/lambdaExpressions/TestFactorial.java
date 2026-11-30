package Practice.lambdaExpressions;

public class TestFactorial {
	public static void main(String[] args) {
		Factorial a = n -> {
			int fact = n;
			if (n <= 0) {
				return 1;
			} else {
				for (int i = n - 1; i > 0; i--) {
					fact = fact * (i);
				}
				return fact;
			}
		};

		System.out.println(a.getFactorial(5));
	}

}
