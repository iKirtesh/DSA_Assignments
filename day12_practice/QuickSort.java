package day12_practice;

public class QuickSort {

	public static void main(String[] args) {
		int[] arr = {25, 57, 48, 37, 12, 92, 86, 33};
		quickSort(arr, 0, arr.length - 1);
		System.out.println("Sorted Array: ");
		for(int num : arr) {
			System.out.print(num + " ");
		}
	}

	private static void quickSort(int[] arr, int low, int high) {
		if(low >= high) return;
		int partitionIndex = findPartition(arr, low, high);
		quickSort(arr, low, partitionIndex-1);
		quickSort(arr, partitionIndex+1, high);
	}

	private static int findPartition(int[] arr, int low, int high) {
		int pivot = arr[high];
		int border = low - 1;
		
		for(int i = low ; i < high ; i++) {
			if(arr[i] < pivot) {
				border++;
				swap(arr, border, i);
			}
		}
		swap(arr, border+1, high);
		return border+1;
	}

	private static void swap(int[] arr, int index1, int index2) {
		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;
		
	}

}
