package Practice._1_variable;

import java.util.Arrays;
import java.util.Scanner;

public class mock {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter nums of row");
		int row=sc.nextInt();
		System.out.println("Enter nums of col");
		int col= sc.nextInt();
		int[][] arr= new int[row][col];
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.println("enter element postion row "+i+" col "+j );
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("Using deepToString :- ");
		System.out.println(Arrays.deepToString(arr));
		System.out.println();
		System.out.println("Using enhanced for loop :- ");
         for(int[] a :arr) {
        	 for(int b: a) {
        		 System.out.print(b+" ");
        	 }
        	 System.out.println();
         }
		
		sc.close();
	}

}
