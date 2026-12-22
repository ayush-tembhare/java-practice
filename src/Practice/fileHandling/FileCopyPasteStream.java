package Practice.fileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopyPasteStream {
	public static void main(String[] args) throws IOException {
		FileInputStream filein = new FileInputStream("E:\\JavaPractice045\\FileHandlingStorage\\copy.txt");
		FileOutputStream fileout = new FileOutputStream("E:\\JavaPractice045\\FileHandlingStorage\\paste.txt");
		int i;

		while ((i = filein.read()) != -1) {
			fileout.write(i);
		}
		filein.close();
		fileout.close();
		System.out.println("Data copied successfully");
	}

}
