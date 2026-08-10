package loops;

public class Countdigits {
	public static void main(String[] args) {
		int a = 67847; //this is taking space  4bytes
		int length = 0; //this is taking space
		while(a>0) {
			a = a/10;
			length++;
		}
		System.out.println(length);
	}
}
/*How much space does this code is taking?
int size = 8 bytes

  128  64  32  16  8  4  2  1         //8 bits/ 1 bytes



*/