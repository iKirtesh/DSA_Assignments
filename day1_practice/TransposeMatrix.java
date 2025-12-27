package day1_practice;

import java.util.Scanner;

public class TransposeMatrix {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)) {
			int temp = 0;
			int[][] arr = new int[3][3];
			for(int i = 0 ; i < 3 ; i++) {
				for(int j = 0 ; j < 3 ; j++) {
					System.out.println("Enter the elements: ");
					arr[i][j] = sc.nextInt();
				}
			}
			
			System.out.println("Matrix before transpose: ");
			for(int i = 0 ; i < 3 ; i++) {
				for(int j = 0 ; j < 3 ; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
			
			for(int i = 0 ; i < 3 ; i++) {
				for(int j = i+1 ; j < 3 ; j++) {
					temp = arr[i][j];
					arr[i][j] = arr[j][i];
					arr[j][i] = temp;
				}
				System.out.println();
			}
			
			System.out.println("Matrix after transpose: ");
			for(int i = 0 ; i < 3 ; i++) {
				for(int j = 0 ; j < 3 ; j++) {
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		}
	}

}
