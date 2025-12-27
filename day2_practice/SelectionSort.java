package day2_practice;

public class SelectionSort {

	public static void main(String[] args) {
		int arr[] = {10, 3, 5, 7, 43, 24};
		int n = arr.length;
		
		for(int i = 0 ; i < n - 1 ; i++) {
			int minindex = i;
			for(int j = i + 1 ; j < n ; j++) {
				if(arr[j] < arr[minindex]) {
					minindex = j;
				}
			}
			swap(arr, i, minindex);
		}
		
		System.out.println("Sorted Array is: ");
		for(int a : arr) {
			System.out.print(a + " ");
		}
		
		
	}

	private static void swap(int[] arr, int i, int j) {
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
		
	}

}
