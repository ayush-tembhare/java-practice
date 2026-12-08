package Practice.exceptionHandling.customException;

import java.util.Scanner;

public class TestNumException {

	public void checkNum(String mobnum) {
		if (mobnum.length() == 13 && mobnum.charAt(0) == '+' && mobnum.charAt(1) == '9' && mobnum.charAt(2) == '1') {
			System.out.println("valid num");
		} else {
			throw new InvalidPhoneNum("num is invalid my custom");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("ENter ur mobile num");
		String mobnum = sc.nextLine();
		TestNumException t = new TestNumException();
		t.checkNum(mobnum);
		sc.close();

	}

}
