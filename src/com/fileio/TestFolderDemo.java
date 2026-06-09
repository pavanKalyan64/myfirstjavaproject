package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFolderDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method is Started!");

		File f1 = new File("D:\\My java\\Pk");

		// Make directory
		boolean isDirectory = f1.mkdir();
		
		System.out.println(f1.canExecute());
		System.out.println(f1.canRead());
		System.out.println(f1.canWrite());

		if (isDirectory) {
			System.out.println("Directory Created Successfuly");

			File f2 = new File(f1, "Kalyan.txt");
			f2.createNewFile();
		} else {
			System.out.println("Something Went wrong");
		}
	}

}
