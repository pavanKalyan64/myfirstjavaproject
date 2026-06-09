package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestBufferedWriterDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("Main method Started");
		FileWriter fw = new FileWriter("D:\\My java\\kalyan.txt");
		BufferedWriter bw = new BufferedWriter(fw);

		bw.write(100);
		bw.newLine();
		bw.write("Hi this is pavan Kalyan");
		bw.newLine();
		bw.write('P');
		bw.close();
		fw.close();
	}

}
