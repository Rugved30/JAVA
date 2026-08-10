package loops;

public class Palindrome {
	public static void main(String[] args) {
		String s = "radas";
		int ans = 0;
		for(int i=0;i<=s.length()/2;i++) {
			int end = s.length() - i -1;
			if(s.charAt(i)==s.charAt(end)) {
				if(i==end) {
					ans = i;
					break;
				}
			}
			else if(s.charAt(i)!=s.charAt(end)) break;
		}
		if(ans>0) System.out.println("palindrome");
		else System.out.println("not a palindrome");
	}
}
