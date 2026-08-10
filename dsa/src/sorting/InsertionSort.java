package sorting;

//its like cards take a element and place it on its correct position.
public class InsertionSort {
	public static void main(String[] args) {
		int[] arr = {17,5,18,3,2,20,6};
		for(int i=1;i<arr.length;i++) {        //i=1          i=2           i=3
			int key = arr[i];                  //key=5,       key = 18      key=3
			int j = i-1;                       //j=0;         j = 1         j=2
			
			while(j>=0 && arr[j]>key) {        //yes && 17>5,  yes && 5>18  yes && 18>3
				arr[j+1] = arr[j];             //arr[1] = 17                arr[3]=18
				j--;                           // j = -1                    j=1
																		//	{5,17, ,18}
			}															//	yes && 17>3
			arr[j+1] = key;                    // arr[0] = 5                arr[2]= 17
																		//	j=0	
																		/*  {5, ,17,18}
																		 * 	yes && 5>3
																		 *  arr[1] = 5
																		 *  j= -1
																		 *  arr[0] = 3
																		 */
		}
		
		for(int ar : arr) {                    // {5,17,18,3,2,20,6}        {3,5,17,18,2,20,6}
			System.out.println(ar);
		}
	}
}
