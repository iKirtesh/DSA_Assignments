package day5_practice;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseKElements {
	
	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<>();
		
		queue.add(10);
		queue.add(20);
		queue.add(30);
		queue.add(40);
		queue.add(50);
		queue.add(60);
		queue.add(70);
		
		int k = 4;
		
		reverseFirstk(queue, k);
		
		System.out.println(queue);

	}

	private static void reverseFirstk(Queue<Integer> queue, int k) {
		if(queue.isEmpty() || k <= 0 || k > queue.size()) {
			return;
		}
		
		Stack<Integer> stack = new Stack<>();
		
		for(int i = 0 ; i < k ; i++) {
			stack.push(queue.poll());
		}
		
		while(!stack.isEmpty()) {
			queue.add(stack.pop());
		}
		
		int remaining = queue.size() - k;
		
		for(int i = 0 ; i < remaining ; i++) {
			queue.add(queue.poll());
		}
		
	}

}
