package loops;

public class Pattern1 {
	public static void main(String[] args) {
		for(int i=1;i<=8;i++) {
			//space
			if(i<=4) {
				for(int space=1;space<=4-i;space++) {
					System.out.print(" ");
				}
				for(int j=1;j<=i;j++) {
					System.out.print("* ");
				}
			}
			for(int space=1;space<=i-5;space++) {
				System.out.print(" ");
			}
			for(int j=4;j>0;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
