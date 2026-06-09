package com.langfundamentals;



public class Demo {
	
	static int a;
	String b;
static {
	a=36;
System.out.println(a);
}
{
	b="pavan";
	System.out.println(b);
	
}
static void display() {
	int a=91;
	System.out.println(a);
}
void hello(){
	String b="Kalyan";
	System.out.println(b);
}

	public static void main(String[] args) {
		Demo d = new Demo();
		display();
		d.hello();
		

	}

}
