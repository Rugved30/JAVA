package practice;
import java.util.*;


public class SwitchExample3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number1: ");
		int num1 = sc.nextInt();
		System.out.println("Enter number2: ");
		int num2 = sc.nextInt();
		System.out.println("Enter operation sign: ");
		char ch = sc.next().toLowerCase().charAt(0);
		
		switch (ch) {
		case '+': {
			System.out.println(num1+num2);
			break;
		}
		case '-': {
			System.out.println(num1-num2);
			break;
		}
		case '*': {
			System.out.println(num1*num2);
			break;
		}
		case '/': {
			System.out.println(num1/num2);
			break;
		}
		default:
			System.out.println("Correct it");
		}
	}
}
