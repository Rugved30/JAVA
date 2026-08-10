package loops;
   
public class Armstrong {
	public static void main(String[] args) {
		int a =153;
		int copy = a;
		double temp = 0;
		  // 8 bytes
		while(copy>0) {
			
			temp += Math.pow(copy%10, 3);
			
			copy = copy/10;
		}
		if(a == temp) System.out.println("armstrong");
		else System.out.println("not a armstrong");
	}
}
 