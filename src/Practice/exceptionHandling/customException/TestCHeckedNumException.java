package Practice.exceptionHandling.customException;

import java.util.Scanner;

public class TestCHeckedNumException {
	public void checkedNum(String mobnum) throws CHeckedInvalidPhoneNum {
		if (mobnum.length() == 13 && mobnum.charAt(0) == '+' && mobnum.charAt(1) == '9' && mobnum.charAt(2) == '1') {
			System.out.println("valid num");
		} else {
			throw new CHeckedInvalidPhoneNum("num is invalid my custom");
		}
	}

	public static void main(String[] args) throws CHeckedInvalidPhoneNum {
		Scanner sc = new Scanner(System.in);

		System.out.println("ENter ur mobile num");
		String mobnum = sc.nextLine();
		TestCHeckedNumException t = new TestCHeckedNumException();
		t.checkedNum(mobnum);
		sc.close();

	}

}
