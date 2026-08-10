package loops;

public class Reverse {
	public static void main(String[] args) {
		int a = 677;
		
		//String s = "";
		int reverse = 0;
		while(a>0) {
			int temp = a%10;
			reverse = reverse*10 + temp; 
			
			//s += temp;
			a = a/10;
		}
		//System.out.println(Integer.parseInt(s));
		System.out.println(reverse);
	}
}


/* 
 * 1. I first saved the file as Reverse.java 
 * 




*/
