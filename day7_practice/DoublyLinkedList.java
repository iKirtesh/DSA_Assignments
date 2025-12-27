package day7_practice;

public class DoublyLinkedList {

	public static void main(String[] args) {
		DoubleLinkedList list = new DoubleLinkedList();
		list.insertAtHead(20);
		list.insertAtHead(10);
		list.insertAtHead(5);
		list.forwardTraversal();
		list.insertAtTail(30);
		
		System.out.println();
		list.forwardTraversal();
		
		System.out.println();
		list.insertAtIndex(25, 3);
		list.forwardTraversal();
		
		System.out.println();
		list.deleteAtHead();
		list.forwardTraversal();
		
		System.out.println();
		list.deleteAtTail();
		list.forwardTraversal();
		
		System.out.println();
		list.backwardTraversal();
		
		System.out.println();
		list.deleteAtIndex(1);
		list.forwardTraversal();
		
		System.out.println();
		list.insertAtHead(5);
		list.insertAtTail(30);
		list.insertAtTail(35);
		list.forwardTraversal();
		list.deleteByValue(30);
		
		System.out.println();
		list.forwardTraversal();
		
		System.out.println();
		if(list.searchByValue(25)) {
			System.out.println("25 is present in the list");
		}
		else {
			System.out.println("25 is not present in the list");
		}
		
		System.out.println();
		System.out.println("Size of list: " + list.sizeOfList());
		
		System.out.println();
		if(list.isEmpty()) {
			System.out.println("List is Empty");
		}
		else {
			System.out.println("List is not Empty");
		}
	}
}

class Node{
	int data;
	Node prev;
	Node next;
	
	public Node(int data) {
		this.data = data;
		this.prev = null;
		this.next = null;
	}
}

class DoubleLinkedList {
	Node head;
	Node tail;
	
	public void insertAtHead(int data) {
		Node newNode = new Node(data);
		
		if(head == null) {
			head = tail = newNode;
			return;
		}
		
		newNode.next = head;
		head.prev = newNode;
		head = newNode;	
	}
	
	public void insertAtTail(int data) {
		Node newNode = new Node(data);
		
		if(tail == null) {
			head = tail = newNode;
			return;
		}
		
		tail.next = newNode;
		newNode.prev = tail;
		tail = newNode;
	}
	
	public void forwardTraversal() {
		Node current = head;
		
		while(current != null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
	}
	
	
	public void insertAtIndex(int data, int index) {
		if(index == 0) {
			insertAtHead(data);
			return;
		}
		
		Node current = head;
		
		for(int i = 0 ; i < index-1 ; i++) {
			current = current.next;
		}
		
		if(current == null) {
			System.out.println("Index value is invalid");
			return;
		}
		
		if(current == tail) {
			insertAtTail(data);
			return;
		}
		
		Node newNode = new Node(data);
		
		newNode.next = current.next;
		newNode.prev = current;
		
		current.next.prev = newNode;
		current.next = newNode;
	}
	
	public void deleteAtHead() {
		if(head == null) {
			System.out.println("Doubly linked list is not created");
			return;
		}
		
		if(head == tail) {
			head = tail = null;
			return;
		}
		
		Node temp = head;
		head = temp.next;
		temp.next = null;
		head.prev = null;
	}
	
	public void deleteAtTail() {
		if(tail == null) {
			System.out.println("Doubly linked list is empty");
			return;
		}
		
		if(head == tail) {
			head = tail = null;
			return;
		}
		
		Node temp = tail;
		tail = temp.prev;
		tail.next = null;
		temp.prev = null;
	}
	
	public void deleteByValue(int value) {
		if(head == null) {
			System.out.println("Nothing to delete");
			return;
		}
		
		Node current = head;
		while(current.data != value && current != null) {
			current = current.next;
		}
		
		Node prevNode = current.prev;
		Node nextNode = current.next;
		prevNode.next = nextNode;
		nextNode.prev = prevNode;
		current.prev = null;
		current.next = null;
	}
	
	public void deleteAtIndex(int index) {
		if(index == 0) {
			deleteAtHead();
			return;
		}
		
		Node current = head;
		
		for(int i = 0 ; i < index - 1 ; i++) {
			current = current.next;
		}
		
		Node temp = current.next;
		current.next = temp.next;
		temp.next.prev = current;
		temp.next = null;
		temp.prev = null;
	}
	
	public boolean searchByValue(int value) {
		Node temp = head;
		
		while(temp != null) {
			if(temp.data == value) {
				return true;
			}
			temp = temp.next;
		}
		
		return false;
	}
	
	public int sizeOfList() {
		return sizeOfList(head);
	}
	
	public int sizeOfList(Node head) {
		if(head == null) {
			System.out.println("Doubly Linked List not created");
			return 0;
		}
		
		Node temp = head;
		int size = 0;
		
		while(temp != null) {
			size++;
			temp = temp.next;
		}
		
		return size;
	}
	
	public boolean isEmpty() {
		return isEmpty(head);
	}
	
	public boolean isEmpty(Node head) {
		if(head == null) {
			return true;
		}
		
		return false;
	}
	
	public void backwardTraversal() {
		Node temp = tail;
		
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.prev;
		}
	}
	
}
