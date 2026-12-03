package JavaTPoint._3Array_Programs;

public class Find2ndSmallest {
	public static void main(String[] args) {

		int[] arr = { 1, 7, 5, 9, 2, 3, 10, 6 };

		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min1) {
				min2 = min1;
				min1 = arr[i];
			} else if (arr[i] < min2 && arr[i] != min1) {
				// Current number is between smallest and secondSmallest
				min2 = arr[i];
			}
		}

		System.out.println("The 2nd Smallest num in array is  " + min2);
	}

}
