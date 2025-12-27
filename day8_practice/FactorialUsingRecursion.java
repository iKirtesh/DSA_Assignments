package day8_practice;

public class FactorialUsingRecursion {

	public static void main(String[] args) {
		int n = 6;
		int fact = factorialUsingRecursion(n);
		System.out.println("Factorial: " + fact);
	}

	private static int factorialUsingRecursion(int n) {
		if(n == 0 || n == 1) return 1;
		return n * factorialUsingRecursion(n-1);
	}

}
