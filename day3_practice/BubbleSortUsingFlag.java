package day3_practice;

public class BubbleSortUsingFlag {

	public static void main(String[] args) {
		int arr[] = {10, 3, 8, 4, 2, 7};
		int n = arr.length;
		
		boolean flag = false;
		for(int i = 0 ; i < n - 1 ; i++) {
			flag = false;
			for(int j = 0 ; j < n - i - 1 ; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					flag = true;
				}
			}
			if(!flag) {
				break;
			}
		}
		
		System.out.println("Sorted Array:");
		for(int i = 0 ; i < n ; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
