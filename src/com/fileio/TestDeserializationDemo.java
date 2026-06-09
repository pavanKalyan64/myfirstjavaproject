package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestDeserializationDemo {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream fis=new FileInputStream("D:\\\\My java\\user.ser");
		ObjectInputStream ois =new ObjectInputStream(fis);
		
		User user=(User) ois.readObject();
		System.out.println(user.name);
		System.out.println(user.password);
		ois.close();
	}

}
