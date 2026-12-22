package Practice.fileHandling;

import java.io.File;

public class FileInfo {
	public static void main(String[] args) {
		File f1 = new File("E:\\JavaPractice045\\FileHandlingStorage\\Read.txt");
		if (f1.exists()) {
			System.out.println("FIle Name:= " + f1.getName());
			System.out.println("File Path:= " + f1.getPath());
			System.out.println("Total Space := " + f1.getTotalSpace());
			System.out.println("Usable space := " + f1.getUsableSpace());
			System.out.println("Free Space := " + f1.getFreeSpace());
			System.out.println("Is this File Executable? := " + f1.canExecute());
			System.out.println("Is this File is Readable:= " + f1.canRead());
			System.out.println("Is this File is Writable:= " + f1.canWrite());
		} else {
			System.out.println("File not Found >>>");
		}
	}

}
