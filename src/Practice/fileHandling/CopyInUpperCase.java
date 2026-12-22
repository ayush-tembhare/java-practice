package Practice.fileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyInUpperCase {
	public static void main(String[] args) throws IOException {
		FileInputStream filein = new FileInputStream("E:\\JavaPractice045\\FileHandlingStorage\\copyforUppercase.txt");
		FileOutputStream fileout = new FileOutputStream(
				"E:\\JavaPractice045\\FileHandlingStorage\\pasteInUpperCase.txt");
		byte b1[] = new byte[filein.available()];
		filein.read(b1);
		String s1 = new String(b1);
		s1 = s1.toUpperCase();
		b1 = s1.getBytes();
		fileout.write(b1);
		filein.close();
		fileout.close();
		System.out.println("Data copied successfully");
	}

}
