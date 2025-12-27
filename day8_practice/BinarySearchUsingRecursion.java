package day8_practice;

import java.util.Arrays;

public class BinarySearchUsingRecursion {

	public static void main(String[] args) {
		int[] arr = {2, 45, 67, 7, 8, 50, 23, 82};
		Arrays.sort(arr);
		for(int i : arr) {
			System.out.print(i + " ");
		}
		System.out.println();
		int target = 67;
		int pos = binarySearch(arr, target);
		System.out.println("The number " + target + " is present at position: " + pos);
	}

	private static int binarySearch(int[] arr, int target) {
		int result = binarySearchUsingRecursion(arr, target, 0, arr.length-1);
		return result;
	}

	private static int binarySearchUsingRecursion(int[] arr, int target, int left, int right) {
		if(left > right) return -1;
		
		int mid = left + (right - left) / 2;
		if(arr[mid] == target) return mid;
		if(arr[mid] > target) {
			return binarySearchUsingRecursion(arr, target, left, mid-1);
		}
		else {
			return binarySearchUsingRecursion(arr, target, mid+1, right);
		}
	}

}
