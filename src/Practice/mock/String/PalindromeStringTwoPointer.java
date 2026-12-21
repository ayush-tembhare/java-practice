package Practice.mock.String;

import java.util.Scanner;

public class PalindromeStringTwoPointer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your string:");
		String s = sc.nextLine();

		// Normalize case (optional: remove non-alphanumeric chars if needed)
		String clean = s.toLowerCase();

		boolean isPalindrome = true;
		int left = 0;
		int right = clean.length() - 1;

		while (left < right) {
			if (clean.charAt(left) != clean.charAt(right)) {
				isPalindrome = false;
				break;
			}
			left++;
			right--;
		}

		if (isPalindrome) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a palindrome");
		}

		sc.close();
	}

}
