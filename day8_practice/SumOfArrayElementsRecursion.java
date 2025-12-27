package day8_practice;

public class SumOfArrayElementsRecursion {

	public static void main(String[] args) {
		int[] arr = {1, 2, 30, 4, 5};
		int result = sumOfElements(arr, arr.length);
		System.out.println("Sum of array elements: " + result);
	}

	private static int sumOfElements(int[] arr, int size) {
		if(size == 0) return 0;
		
		int lastOne = arr[size-1];
		int rest = sumOfElements(arr, size - 1);		
		return lastOne + rest;
	}
	

}
