package Practice.Arrays;

import java.util.Arrays;

public class RemoveFromArray {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50, 60 };
		int[] arr2 = new int[arr.length - 1];
		System.out.println("The index of target element is " + removeElement(arr, arr2));
		System.out.println(Arrays.toString(arr2));
	}

	public static int removeElement(int[] arr, int[] arr2) {
		int j = 0;
		int index = -1;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 40) {
				arr2[j] = arr[i];
				j++;
			} else {
				index = i;
				continue;
			}
		}
		return index;

	}

}
