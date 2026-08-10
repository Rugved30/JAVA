package loops;

import java.util.*;

public class doWhile1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.println("enter id: ");
			int id = sc.nextInt();
			
			System.out.println("enter name: ");
			sc.nextLine();                          //nextLine takes the space after integer input.
			String name = sc.nextLine();
			
			System.out.println(name + " added");
			
			System.out.println("Do you want to add more student? (y/n)");
		}while(sc.next().charAt(0)=='y');
	}
}
