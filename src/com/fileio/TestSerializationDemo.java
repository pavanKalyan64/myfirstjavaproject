package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class User implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3990373066735904452L;
	String name = "Pavan";
	transient String password = "Pavan@123";
}

public class TestSerializationDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("Main method started!");
		User user = new User();
		FileOutputStream fos = new FileOutputStream("D:\\My java\\user.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);

		oos.writeObject(user);
		oos.close();

	}

}
