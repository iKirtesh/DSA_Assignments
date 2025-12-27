package day3_practice;

import java.util.Scanner;

public class StackUsingArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the stack: ");
		int size = sc.nextInt();
		
		Stack s = new Stack(size);
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		s.display();
		
		System.out.println();
		s.pop();
		s.pop();
		s.display();
		
		System.out.println();
		s.peek();
		
		sc.close();
	}

}

class Stack {
	private int[] stack;
	private int top;
	private int size;
	
	Stack(int size) {
		this.size = size;
		stack = new int[size];
		top = -1;
	}
	
	public boolean isFull() {
		return top == size - 1;
	}
	
	public boolean isEmpty() {
		return top == -1;
	}
	
	public void push(int data) {
		if(isFull()) {
			System.out.println("Stack overflow!! Cannot push data");
		}
		else {
			stack[++top] = data;
			System.out.println(data + " pushed into stack..");
		}
	}
	
	public void pop() {
		if(isEmpty()) {
			System.out.println("Stack underflow!! Nothing to pop..");
		}
		else {
			System.out.println(stack[top--] + " popped from stack..");
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			System.out.println("Top most element is: " + stack[top]);
		}
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			System.out.println("Stack elements are: ");
			for(int i = top ; i >= 0 ; i--) {
				System.out.print(stack[i] + " ");
			}
		}
	}
}
