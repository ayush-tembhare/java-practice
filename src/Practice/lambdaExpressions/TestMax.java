package Practice.lambdaExpressions;

public class TestMax {
	public static void main(String[] args) {
		MaxOfTwo m = (x, y) -> {
			if (x > y) {
				return x;
			} else {
				return y;
			}
		};
		System.out.println(m.checkMax(10, 6));
	}

}
