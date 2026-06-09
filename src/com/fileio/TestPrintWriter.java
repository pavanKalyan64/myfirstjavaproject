package com.fileio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class TestPrintWriter {

	public static void main(String[] args) throws IOException {
		System.out.println("Main method Staeted");
//		FileWriter fw = new FileWriter("D:\\My java\\pk2.txt");
		FileWriter fw = new FileWriter("D:\\My java\\pk2.txt", true);
		PrintWriter pw = new PrintWriter(fw);

//		pw.println(100);
//		pw.println('P');
//		pw.println(false);
//		pw.println(true);
//		pw.println("Pavan");
//		pw.println(10.5);

		pw.println("Pavn kalyan");
		pw.println(100);
		pw.println('A');
		pw.close();
	}

}
