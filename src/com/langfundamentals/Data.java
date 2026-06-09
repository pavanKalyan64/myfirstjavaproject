package com.langfundamentals;

public class Data {
	byte one;
	short roll;
	int age;
	long number;
	float gpa;
	double salary;
	char gender;
	boolean t ;
	
	void display(){
		System.out.println(one);
		System.out.println(roll);
		System.out.println(age);
		System.out.println(number);
		System.out.println(gpa);
		System.out.println(salary);
		System.out.println(gender);
		System.out.println(t);
		
	}
	
	public static void main(String[] args) {
	 Data d = new Data();
	 d.one =1;
	 d.roll = 36;
	 d.age =22;
	 d.number = 9100576964l;
	 d.gpa =7.5F;
	 d.salary = 40000.00;
	 d.gender ='M';
	 d.t=true;
	 d.display();
	 
	 

	}

}
