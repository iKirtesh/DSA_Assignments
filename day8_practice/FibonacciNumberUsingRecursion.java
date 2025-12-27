package day8_practice;

public class FibonacciNumberUsingRecursion {

	public static void main(String[] args) {
		int pos = 7;
		int num = noAtThatPosInFibo(pos);
		System.out.println("Number is: " + num);
	}

	private static int noAtThatPosInFibo(int pos) {
		if(pos == 0 || pos == 1) return pos;
		return noAtThatPosInFibo(pos - 1) + noAtThatPosInFibo(pos - 2);
	}
	
	

}
