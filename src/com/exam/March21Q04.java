package com.exam;

import java.io.File;
import java.io.IOException;

public class March21Q04 {

	public static void main(String[] args) throws IOException {
		File f = new File("D:\\My java\\kpk.txt");
		if (f.createNewFile()) {
			System.out.println("File Is Created");
		} else {
			System.out.println("File already Created");
		}
	}

}
