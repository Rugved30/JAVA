package sorting;

//Takes maximum to the last by adjacent swap.
public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = {17,5,18,3,2,20,6};
		
		for(int i=arr.length-1;i>0;i--) {
			for(int j=0;j<i;j++) {
				if(arr[i]<arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		for(int ar : arr) {
			System.out.println(ar);
		}
	}
}
