package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestReaderDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method started");

		File f = new File("D:\\My java\\pk2.txt");
		FileReader fr = new FileReader(f);

		// Reads a single character.
		int i = fr.read();

		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();
		}

		// Resource leak: 'fr' is never closed
		fr.close();
	}

}
