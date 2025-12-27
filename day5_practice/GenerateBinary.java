package day5_practice;

import java.util.LinkedList;
import java.util.Queue;

public class GenerateBinary {

	public static void main(String[] args) {
		int n = 10;
		generateBinary(n);

	}

	private static void generateBinary(int n) {
		if(n <= 0) {
			return;
		}
		
		Queue<String> queue = new LinkedList<>();
		queue.add("1");
		
		for(int i = 1 ; i <= n ; i++) {
			String current = queue.poll();
			System.out.println(current);
			
			queue.add(current + "0");
			queue.add(current + "1");
		}
		
	}

}