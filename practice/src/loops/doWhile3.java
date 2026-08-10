package loops;

import java.util.Scanner;

public class doWhile3 {
	public static void main(String[] args) {
		int n,copy,sum;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("ENTER A NUMBER TO CHECK PALINDROME: ");
			 n = sc.nextInt();
			 copy = n;
			 sum = 0;
			while(n>0) {
				int temp = n%10;
				sum = sum*10 + temp;
				n = n/10;
			}
			if(copy == sum) System.out.println("Its a palindrome.");
			else System.out.println("its not");
			
		} while (sum!=copy);
	}
}
