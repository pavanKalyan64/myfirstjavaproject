package com.fileio;

import java.io.File;
import java.io.IOException;

public class TsetFileDemo3 {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Sarted");

		File f = new File("D:\\My java\\pk.txt");

		// exist means is there

		if (!f.exists()) {
			f.createNewFile();
		} else {
			System.err.println("This file name is already exists");
		}
	}

}
