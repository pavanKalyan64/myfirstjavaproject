package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("Main mEthod Started!"); 
		
		File f= new File("D:\\My java\\pavan.txt");
		
		boolean isFileCreated=f.createNewFile();
		if(isFileCreated) {
			System.out.println("File Is Created Sucessfully");
		}else {
			System.out.println("Somethig Went wrong");
		}
	}

}
