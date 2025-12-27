package day1_practice;

import java.util.Scanner;

public class RotateMatrix90 {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)) {
			int[][] arr = {{1, 2, 3},
					{4, 5, 6},
					{7, 8, 9}};
			int n = arr.length;
			
			System.out.println("Original array: ");
			for(int i = 0 ; i < n ; i++) {
				for(int j = 0 ; j < n ; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
			
			//Matrix transposed
			for(int i = 0 ; i < 3 ; i++) {
				for(int j = i+1 ; j < 3 ; j++) {
					int temp = arr[i][j];
					arr[i][j] = arr[j][i];
					arr[j][i] = temp;
				}
				System.out.println();
			}
			
			for(int i = 0 ; i < n ; i++) {
				int left = 0;
				int right = n-1;
				while(left < right) {
					int temp = arr[i][left];
					arr[i][left] = arr[i][right];
					arr[i][right] = temp;
					left++;
					right--;
					
				}
			}
			
			
			for(int i = 0 ; i < n ; i++) {
				for(int j = 0 ; j < n ; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		 
		}

	}

}
