package day1_practice;

import java.util.Scanner;

public class RowColMaxSum {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the size of array: ");
			int n = sc.nextInt();
			int[][] arr = new int[n][n];
			int maxRowSum = 0;
			int maxColSum = 0;
			
			for(int i = 0 ; i < n ; i++) {
				for(int j = 0 ; j < n ; j++) {
					System.out.println("Enter the element: ");
					arr[i][j] = sc.nextInt();
				}
			}
			
			for(int i = 0 ; i < n ; i++) {
				int rowSum = 0;
				for(int j = 0 ; j < n ; j++) {
					rowSum += arr[i][j];
				}
				
				if(rowSum > maxRowSum) {
					maxRowSum = rowSum;
				}
			}
			
			for(int j = 0 ; j < n ; j++) {
				int colSum = 0;
				
				for(int i = 0 ; i < n ; i++) {
					colSum += arr[i][j];
				}
				
				if(colSum > maxColSum) {
					maxColSum = colSum;
				}
				
			}
			
			System.out.println("Max Row Sum: " + maxRowSum);
			System.out.println("Max Column Sum: " + maxColSum);
			
		}
	}

}
