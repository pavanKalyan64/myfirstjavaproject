package com.labs;

public class ElectricityBill {
	int u=200;
	double r=6.00;
	static double g=0.05;
	double basebill=u*r;
	double finalbill=basebill+(basebill*g);
	
	static void calculategst(double basebill) {
		double cal=basebill*g;
		System.out.println(cal);
	}

	void Finallbill() {
		System.out.println(u);
		System.out.println(r);
		System.out.println(g);
		calculategst(basebill);
		System.out.println(basebill);
		System.out.println(finalbill);
		}
	public static void main(String[] args) {
		ElectricityBill e1=new ElectricityBill();
		e1.Finallbill();
		
	}

}
