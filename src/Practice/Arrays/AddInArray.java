package Practice.Arrays;

import java.util.Arrays;

public class AddInArray {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 60 };
		int[] arr2 = new int[arr.length + 1];

		for (int i = 0; i < arr.length; i++) {
			if (i == 4) {
				arr2[i] = 50;
				arr2[i + 1] = arr[i];
			} else {
				arr2[i] = arr[i];
			}

		}

		System.out.println(Arrays.toString(arr2));

	}

}
