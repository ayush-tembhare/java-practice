package Practice.fileHandling;

import java.io.FileInputStream;
import java.io.IOException;

public class FIleInputSTream {
	public static void main(String[] args) throws IOException {
		FileInputStream filein = new FileInputStream("E:\\JavaPractice045\\FileHandlingStorage\\Read.txt");
		int i;

		while ((i = filein.read()) != -1) {
			System.out.print((char) i);
		}
		filein.close();
	}

}
