package day5_practice;

class Node {
	int data;
	Node next;
	
	public Node(int data) {
		this.data = data;
		this.next = null;
	}
}

class LinkedList {
	Node head;
	
	Node newNode = new Node(10);
	
	
	public void add(int data) {
		if(head == null) {
			head = newNode;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
		System.out.println("Added to Linkedlist: " + newNode.data);
	}
	
	
	public void display() {
		Node temp = head;
		while(temp.next != null) {
			System.out.println(temp.data + "->");
		}
	}
}

public class SimpleLinkedList {

	public static void main(String[] args) {
		LinkedList node = new LinkedList();
		
		node.add(10);
		node.add(20);
		node.add(30);
		
		node.display();

	}

}
