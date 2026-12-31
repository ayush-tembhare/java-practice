package Practice.Arrays._2D_Arrays;

public class MatrixMultiplication {
	public static void main(String[] args) {
		int[][] arr1 = { { 53, 6 }, { 71, 86 } };

		int[][] arr2 = { { 19, 20 }, { 36, 47 } };

		int rows1 = arr1.length;
		int cols1 = arr1[0].length;
		int cols2 = arr2[0].length;

		int[][] result = new int[rows1][cols2];

		// Multiply row i of arr1 with column j of arr2
		for (int i = 0; i < rows1; i++) {
			for (int j = 0; j < cols2; j++) {
				for (int k = 0; k < cols1; k++) {
					result[i][j] += arr1[i][k] * arr2[k][j];
				}
			}
		}

		// Print the resultant matrix
		System.out.println("Resultant Matrix:");
		for (int i = 0; i < result.length; i++) {
			for (int j = 0; j < result[i].length; j++) {
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}
	}
}