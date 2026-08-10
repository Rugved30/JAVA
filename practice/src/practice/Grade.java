package practice;

import java.util.*;

public class Grade {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your marks: ");
		
		int marks = sc.nextInt();
		
		if(marks<0 || marks>100) {
			System.out.println("Enter valid marks.");
		}
		else if(marks>0 && marks<35) System.out.println("FAIL");
		else if(marks>=35 && marks<=50) System.out.println("C Grade");
		else if(marks>50 && marks<=80) System.out.println("B GRADE");
		else if(marks>80 && marks<=100) System.out.println("A GRADE");
	}
}
