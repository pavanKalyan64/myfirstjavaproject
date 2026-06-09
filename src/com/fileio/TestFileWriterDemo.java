package com.fileio;

import java.io.FileWriter;
import java.io.IOException;

public class TestFileWriterDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");

		FileWriter fw = new FileWriter("D:\\My java\\pavan.txt");

		fw.write(100);
		fw.write('\n');
		fw.write('A');
		fw.write('\n');
		fw.write("KALYAN");
		fw.flush();
		fw.close();
	}

}
