package practice;

import java.util.*;

public class Character {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter character: ");
		char ch = sc.next().charAt(0);
		
		if(ch>=65 && ch<=90) {
			System.out.println("character in upper case" );
		}
		else if(ch>=97 && ch<=122) {
			System.out.println("character in lower case ");
		}
		else {
			System.out.println("wrong input");
		}
	}
}
