package loops;

import java.util.*;

public class doWhile2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("ENTER A NUMBER TO CHECK PALINDROME: ");
			int n = sc.nextInt();
			int copy = n;
			int sum = 0;
			while(n>0) {
				int temp = n%10;
				sum = sum*10 + temp;
				n = n/10;
			}
			if(copy == sum) System.out.println("Its a palindrome.");
			else System.out.println("its not");
			System.out.println("do you want to continue? (y/n)");
		} while (sc.next().charAt(0) == 'y');
	}
}
