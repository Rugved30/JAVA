package sorting;

//takes minimum element to the front.

public class SelectionSort {
	public static void main(String[] args) {
		int[] arr = {17,5,18,3,2,20,6};
		for(int i=0;i<arr.length-1;i++) {
			int min = i;
			for(int j=i;j<arr.length;j++) {
				if(arr[min]>arr[j]) min = j;
			}
			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
		for(int ar : arr) {
			System.out.println(ar);
		}
	}
}
