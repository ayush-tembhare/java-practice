package Practice.fileHandling;

import java.io.FileOutputStream;
import java.io.IOException;

public class FIleOutputStream {
	public static void main(String[] args) throws IOException {

		FileOutputStream fileout = new FileOutputStream("E:\\JavaPractice045\\FileHandlingStorage\\write.txt");
		fileout.write(90);
		String s = "  ";
		byte[] b1 = s.getBytes();
		fileout.write(b1);
		String s1 = "This file is created by FIleOutputStream ";
		byte b[] = s1.getBytes();
		fileout.write(b);
		System.out.println("FIle created successfully");
		fileout.close();

	}

}
