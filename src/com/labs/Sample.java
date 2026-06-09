package com.labs;

public class Sample {
	
	static long l =36;
	 float f =69.0f;
	 
	 void display(){
		 System.out.println(f);
		 lab();
		 
	 }
	 static void lab(){
		 System.out.println(l);
		 
	 }

	public static void main(String[] args) {
		Sample s=new Sample();
		s.display();
		
	}

}
