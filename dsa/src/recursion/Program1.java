package recursion;

public class Program1 {
	public int sum(int n) {
		if(n==0) return 0;
		return n + sum(n-1);
	}
	public static void main(String[] args) {
		Program1 obj = new Program1();
		int ans = obj.sum(5);
		System.out.println(ans);
	}
}
