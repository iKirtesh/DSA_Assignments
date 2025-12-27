package day11_practice;

import java.util.HashMap;
import java.util.Map;

public class FibonacciUsingMap {

	static Map<Integer, Long> memo = new HashMap<>();
	
	public static void main(String[] args) {
		int pos = 7;
		long num = noAtThatPosInFibo(pos);
		System.out.println("Number is: " + num);

	}

	private static Long noAtThatPosInFibo(int pos) {
		if(pos == 0 || pos == 1) return (long) pos;
		
		if(memo.containsKey(pos)) {
			return memo.get(pos);
		}
		else {
			long result = noAtThatPosInFibo(pos - 1) + noAtThatPosInFibo(pos - 2);
			memo.put(pos, result);
			return result;
		}
	}
}
