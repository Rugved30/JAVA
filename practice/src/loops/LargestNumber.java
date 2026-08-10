package loops;

public class LargestNumber {
	public static void main(String[] args) {
		int a = 153;
		int b = 0;
		while(a>0) {
			int temp = a%10;
			if(b<temp) b = temp;
			a = a/10;
		}
		System.out.println(b);
	}
}
