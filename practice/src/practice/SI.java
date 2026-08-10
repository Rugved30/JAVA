package practice;

import java.util.*;

public class SI {
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter your age: ");
			int age = sc.nextInt();
			int ageAns = 60 - age;
			if(ageAns==0) {
				System.out.println("No loan ");
				System.exit(0);
			}
			else {
				System.out.println("You have to pay the loan in " + ageAns + "years.");
			}
			System.out.println("enter principal: ");
			int p = sc.nextInt();
			if(p<0) {
				System.out.println("Enter a valid number");
				System.exit(0);
			}
			System.out.println("enter rate: ");
			int r = sc.nextInt();
															
			int n =ageAns;
			if(n>30 || n<0) {
				System.out.println("error");
				System.exit(n);
			}
			double ans = (p * r * n) / 100;
			System.out.println("Simple Interest: "+ ans );
		}
}
