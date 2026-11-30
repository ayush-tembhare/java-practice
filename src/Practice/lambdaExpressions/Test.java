package Practice.lambdaExpressions;

import java.util.Arrays;

public class Test {
	public static void main(String[] args) {

		IsAnagrams s = (x, y) -> {
			if (x.length() != y.length()) {
				return false;
			} else {
				char[] c1 = x.toCharArray();
				char[] c2 = y.toCharArray();
				Arrays.sort(c1);
				Arrays.sort(c2);
				if (Arrays.equals(c1, c2)) {
					return true;
				} else {
					return false;
				}

			}
		};
		boolean result = s.checkAnagrams("silent", "listen");

		System.out.println(result);
	}

}
