package day8_practice;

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
	
	public void add(int data) {
		Node newNode = new Node(data);
		if(head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
//		System.out.println("Added to Linkedlist: " + newNode.data);
	}
	
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + "->");
			temp = temp.next;
		}
		System.out.print("null");
	}
	
	public Node reverse() {
		head = reverse(head);
		return head;
	}
	
	public Node reverse(Node head) {
		if(head == null || head.next == null) {
			return head;
		}
		
		Node newHead = reverse(head.next);
		head.next.next = head;
		head.next = null;
		return newHead;
	}
}

public class ReverseLinkedList {

	public static void main(String[] args) {
		LinkedList node = new LinkedList();
		
		node.add(10);
		node.add(20);
		node.add(30);
		
		node.display();
		
		System.out.println();
		node.reverse();
		node.display();

	}

}
