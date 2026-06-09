package com.exam;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class March21Q2 {

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new FileReader("D:\\My java\\kpk.txt"));

		System.out.println(br.readLine());
		br.close();
	}

}
