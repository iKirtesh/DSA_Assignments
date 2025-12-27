package day9_practice;

public class MergeSortUsingTempRecursion {

	public static void main(String[] args) {
		int[] arr = {38, 27, 43, 3, 9, 82, 10};
		int[] temp = new int[arr.length];
		mergeSort(arr, 0, arr.length-1, temp);
		for(int i : arr) {
			System.out.print(i + " ");
		}
	}

	private static void mergeSort(int[] arr, int left, int right, int[] temp) {
		if(left == right) return;
		if(left < right) {
			int mid = left + (right - left) / 2;
			mergeSort(arr, left, mid, temp);
			mergeSort(arr, mid+1, right, temp);
			merge(arr, left, right, mid, temp);
		}
		
	}

	private static void merge(int[] arr, int left, int right, int mid, int[] temp) {
		
		System.arraycopy(arr, left, temp, left, right - left + 1);
		
		int i = left;
		int j = mid + 1;
		int k = left;
		
		while(i <= mid && j <= right) {
			if(temp[i] < temp[j]) {
				arr[k++] = temp[i++];
			}
			else {
				arr[k++] = temp[j++];
			}
		}
		
		while(i <= mid) {
			arr[k++] = temp[i++];
		}
		
		while(j <= right) {
			arr[k++] = temp[j++];
		}
		
	}

}
