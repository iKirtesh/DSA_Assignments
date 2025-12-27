package day6_practice;

class Node {
	int data;
	Node next;
	public Node(int data) {
		super();
		this.data = data;
		this.next = null;
	}
}

class LinkedList {
	Node top;
	
	public void push(int data) {
		Node newNode = new Node(data);
		
		if(top == null) {
			top = newNode;
		} else {
			newNode.next = top;
			top = newNode;
		}
		
	}
	
	public int peek() {
		return top.data;
	}
	
	public int pop() {
		if(isEmpty()) {
			System.out.println("Cannot pop!!");
			return -1;
		}
		
		else {
			int data = top.data;
			top = top.next;
			return data;
		}
		
	}

	public boolean isEmpty() {
		return top == null;
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Stack is Empty, nothing to display!!");
			return;
		}
		else {
			Node temp = top;
			while(temp != null) {
				System.out.print(temp.data + " ");
				temp = temp.next;
			}
		}
	}
	
}

public class StackUsingLinkedList {

	public static void main(String[] args) {
		LinkedList list = new LinkedList();
		
		list.push(10);
		list.push(20);
		list.push(30);
		list.push(40);
		
		list.display();
		
		System.out.println();
		System.out.println(list.pop());
		System.out.println(list.pop());
		System.out.println();
		list.display();
		

	}

}
