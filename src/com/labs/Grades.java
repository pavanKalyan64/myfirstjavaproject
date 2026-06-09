package com.labs;

/*Write a Java program to read the total of six subjects for a student. Calculate the total marks and average marks. 
Display  both total marks and avg. Based on the total marks (out of 600), display the student’s grade according 
to the following criteria:
Total Marks Range	Grade
540 – 600	                 A+
450 – 539	                 A
360 – 449	                  B
270 – 359	                  C
Below 270	                Fail
Note: if marks are given above 600 and below 0(i.e negative marks): display a message like invalid marks.package com.labs;*/
import java.util.Scanner;

public class Grades {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Telugu Marks : ");
		int tel = sc.nextInt();

		System.out.println("Enter English Marks : ");
		int eng = sc.nextInt();

		System.out.println("Enter Hindi Marks : ");
		int hin = sc.nextInt();

		System.out.println("Enter Maths Marks : ");
		int mat = sc.nextInt();

		System.out.println("Enter Social Marks : ");
		int so = sc.nextInt();

		System.out.println("Enter Sceince Marks : ");
		int si = sc.nextInt();

		int total = (tel + eng + hin + mat + so + si);
		System.out.println("Total Marks is: " + total);

		int average = (total / 6);
		System.out.println("Average is: " + average);

		if (total >= 540 && total <= 600) {
			System.out.println("Your Grade is A+");
		} else if (total >= 450 && total < 539) {
			System.out.println("Your Grade is A");
		} else if (total >= 360 && total <= 449) {
			System.out.println("Your Grade is B");
		} else if (total >= 270 && total <= 359) {
			System.out.println("Your Grade is C ");
		} else if (total >= 600 || total < 0) {
			System.out.println("Invalid total");
		} else {
			System.out.println("Fail");
		}

	}
}