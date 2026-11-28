package JavaTPoint._3Array_Programs;

public class FIndLargest {
	public static void main(String[] args) {
		
		int[] arr={1,7,5,9,2,3,10,6};
		int largest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(largest<arr[i]) {
				largest=arr[i];
			}
		}
		System.out.println("The largest num in array is  "+ largest);
	}
}
