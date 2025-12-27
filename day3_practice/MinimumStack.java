package day3_practice;

import java.util.Stack;

public class MinimumStack {
	
	private Stack<Integer> mainStack;
	private Stack<Integer> minStack;
	
	public MinimumStack() {
		mainStack = new Stack<>();
		minStack = new Stack<>();
	}
	
	public void push(int x) {
		mainStack.push(x);
		
		if(minStack.isEmpty() || x <= minStack.peek()) {
			minStack.push(x);
		}
	}
	
	public void pop() {
		if(mainStack.isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}
		
		int removed = mainStack.pop();
		
		if(removed == minStack.peek()) {
			minStack.pop();
		}
	}
	
	public int top() {
		if(mainStack.isEmpty()) {
			System.out.println("Stack is empty");
			return 0;
		}
		
		return mainStack.peek();
	}
	
	public int getMin() {
		if(minStack.isEmpty()) {
			System.out.println("Stack is empty");
			return 0;
		}
		return minStack.peek();
	}

	public static void main(String[] args) {
		MinimumStack ms = new MinimumStack();
		
		ms.push(10);
		ms.push(20);
		ms.push(30);
		ms.push(40);
		
		System.out.println("Min: " + ms.getMin());
		ms.pop();
		System.out.println("Min: " + ms.getMin());
		System.out.println("Top: " + ms.top());

	}

}
