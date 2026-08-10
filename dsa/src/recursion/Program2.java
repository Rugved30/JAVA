package recursion;

public class Program2 {
	public int factorial(int n) {
		if(n==1) return 1;
		return n * factorial(n-1);
	}
	
	public static void main(String[] args) {
		Program2 obj = new Program2();
		int ans  = obj.factorial(5);
		System.out.println(ans);
	}
}
