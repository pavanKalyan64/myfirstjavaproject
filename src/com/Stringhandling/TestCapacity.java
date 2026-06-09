package com.Stringhandling;

public class TestCapacity {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer();
		System.out.println(sb.capacity());
		
		StringBuffer s=new StringBuffer("Pavan");
		System.out.println(s.capacity());//instace capacity is 16 +5=21
		
		StringBuffer s1=new StringBuffer();
		s1.append("SrikanthSrikanthSrikanthSrikanthSrikanth");
		s1.append("Srikanth");//whenever the new append we write means above line capacity is 40 now 
		//now formula is 40*2+2=82
		System.out.println(s1.capacity());//Instance Capacity is 16//after reached capacity formula=insatnce capacity*2+2
		
	}

}
