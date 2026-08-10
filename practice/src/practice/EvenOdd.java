package practice;

import java.util.*;

public class EvenOdd {
	public int factorial(int a) {
		int temp = 1;
		for(int i=1;i<=a;i++) {
			temp = i *temp;
		}
		return temp;
	}
	
	public int recursionFactorial(int a, int temp) {
		if(a<1) {
			return temp;
		}
		temp = a * temp;
		return recursionFactorial(a-1,temp);
	}
	
	public int fibonacciSeries(int a) {
		int temp=1;
		for(int i=0;i<=a;i++) {
			temp = i+temp;
		}
		return temp;
	}
	
	public void pattern(int a) {
		
	}
	public static void main(String[] args) {
		
		EvenOdd obj = new EvenOdd();
		int temp = obj.fibonacciSeries(5);
		System.out.println(temp);
		
		
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a number: ");
//		int n = sc.nextInt();
//		
//		if(n%2==0) {
//			System.out.println("Even number");
//		}
//		else {
//			System.out.println("Odd number");
//		}
		
	}
}
