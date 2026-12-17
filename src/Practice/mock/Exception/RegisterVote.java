package Practice.mock.Exception;

import java.util.Scanner;

public class RegisterVote {
	public static void main(String[] args) throws AgeInvalidCustomException {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ur Name");
		String name = sc.nextLine();
		System.out.println("Enter ur age");
		int age = sc.nextInt();
		checkAge(age, name);

		sc.close();

	}

	public static void checkAge(int age, String name) throws AgeInvalidCustomException {
		if (age < 18) {
			throw new AgeInvalidCustomException("Age is less than 18 please enter age above 18 ");

		} else {
			System.out.println("Register succesfully  name and age is " + name + " " + age);
		}

	}

}
