package day2_practice;

import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		int arr[] = {5, 6, 2, 45, 67, 4, 1, 98};
		int target = 67;
		Arrays.sort(arr);
		
		System.out.println("Sorted Array: ");
		for(int a : arr) {
			System.out.print(a + " ");
		}
		
		System.out.println();
		
		int index = binarySearch(arr, target);
		System.out.println("Element is present at index: " + index);
		
	}

	private static int binarySearch(int arr[], int target) {
		int low = 0;
		int high = arr.length;
		int mid;
		
		while(low <= high) {
			mid = (low + high) / 2;
			if(arr[mid] == target) {
				return mid;
			}else if(arr[mid] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
				
			}
		}
		
		return -1;
	}

}
