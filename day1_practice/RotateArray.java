package day1_practice;

import java.util.Scanner;

public class RotateArray {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)) {
			int arr[] = {1, 3, 5, 6, 7};
			int k = 3;
			int left = 0;
			int right = arr.length - 1;
			int n = k;
			
			//Reversed Array
			while(left < right) {
				int temp = arr[left];
				arr[left] = arr[right];
				arr[right] = temp;
				left++;
				right--;
			}
			
			//Reversing the elements based on k
			int l = 0; 
			int r = n - 1;
			while(l < r) {
				int temp = arr[l];
				arr[l] = arr[r];
				arr[r] = temp;
				l++;
				r--;
			}

			//Reversing remaining elements
			l = n;
			r = arr.length - 1;
			while(l < r) {
				int temp = arr[l];
				arr[l] = arr[r];
				arr[r] = temp;
				l++;
				r--;
			}
			
			for(int i = 0 ; i < arr.length ; i++) {
				System.out.print(arr[i] + " ");
			}
			
		}

	}

}
