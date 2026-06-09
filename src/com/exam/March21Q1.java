package com.exam;

import java.io.FileWriter;
import java.io.IOException;

// in this Quetion error occur beccause these no Exception 
public class March21Q1 {
	// Unhandled exception type IOException
	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Started");
		FileWriter fw = new FileWriter("D:\\My java\\kp.txt");
		fw.write("Hello File!");
		fw.close();

	}

}
