package day5_practice;

public class InsertionSort {

	public static void main(String[] args) {
		int arr[] = {6, 3, 88, 76, 45, 23, 12};
		int n = arr.length;
		
		for(int arrIndex = 1 ; arrIndex < n ; arrIndex++) {	
			int currentVal = arr[arrIndex];						
			int currentPos = arrIndex - 1; 						
		
			while(currentPos >= 0 && currentVal < arr[currentPos]) {	
				arr[currentPos+1] = arr[currentPos];	
				currentPos--;									
			}							
			arr[currentPos+1] = currentVal;						
		}
		
		
		for(int i = 0 ; i < n ; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
