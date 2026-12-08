package Practice.mock;

import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num 1");
		int n1 = sc.nextInt();
		System.out.println("enter num 2");
		int n2 = sc.nextInt();
		System.out.println(
				"Enter the operation you want to perform 1 for sum | 2 for minus| 3 for multiply | 4 for divison ");
		int ops = sc.nextInt();

		Operations o = new Operations();

		switch (ops) {
		case 1:
			o.sum(n1, n2);
			break;
		case 2:
			o.minus(n1, n2);
			break;
		case 3:
			o.multiply(n1, n2);
			break;
		case 4:
			o.division(n1, n2);
			break;
		default:
			System.out.println("Invalid operation selected.");
		}
		sc.close();

	}

}
