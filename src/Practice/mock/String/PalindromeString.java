package Practice.mock.String;

import java.util.Arrays;
import java.util.Scanner;

public class PalindromeString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ur string");
		String s = sc.nextLine();

		char[] arr = s.toCharArray();
		char[] s2 = new char[arr.length];
		int j = 0;
		for (int i = arr.length - 1; i >= 0; i--) {
			s2[j] = arr[i];
			j++;
		}

		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(s2));
		System.out.println();
		if (Arrays.equals(arr, s2)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a palindrome");
		}
		sc.close();
	}

}
