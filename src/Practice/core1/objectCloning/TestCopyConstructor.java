
package Practice.core1.objectCloning;

public class TestCopyConstructor {
	public static void main(String[] args) {
		int[] initialMarks = { 85, 90, 78 };
		StudentMarks original = new StudentMarks("Ayush", initialMarks);

		// --- TEST 1: SHALLOW COPY ---
		StudentMarks shallowCopy = new StudentMarks(original, false);
		shallowCopy.updateMark(0, 40); // Mutates shared array!

		System.out.println("=== After Shallow Copy Modification ===");
		System.out.println("Original     : " + original); // Changed to 40!
		System.out.println("Shallow Copy : " + shallowCopy); // Changed to 40!

		// Reset original mark back to 85
		original.updateMark(0, 85);

		// --- TEST 2: DEEP COPY ---
		StudentMarks deepCopy = new StudentMarks(original, true);
		deepCopy.updateMark(1, 55); // Mutates only deepCopy's array

		System.out.println("\n=== After Deep Copy Modification ===");
		System.out.println("Original  : " + original); // Stays 90!
		System.out.println("Deep Copy : " + deepCopy); // Changed to 55!
	}
}
