package Practice.lambdaExpressions;

public class TestPalindrome {
	public static void main(String[] args) {
		NumPalindrome p = n -> {
			int copy = n;
			int rev = 0;
			while (n > 0) {
				int last = n % 10;
				rev = (rev * 10) + last;
				n = n / 10;
			}
			if (copy == rev) {
				return true;
			} else {
				return false;
			}
		};
		System.out.println(p.checkPlaindrome(112211));
	}

}
