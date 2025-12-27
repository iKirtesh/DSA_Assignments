package day7_practice;

public class SinglyLinkedList {

	public static void main(String[] args) {
		Nodee head = new Nodee(1);
		head.next = new Nodee(2);
		head.next.next = new Nodee(3);
		head.next.next.next = new Nodee(4);
		head.next.next.next.next = new Nodee(5);
		
//		head.next.next.next.next.next = head.next.next;
		
		if(hasCycle(head)) {
			System.out.println("Cycle detected in singly linked list");
		}
		else {
			System.out.println("No cycle detected");
		}

	}

	
	private static boolean hasCycle(Nodee head) {
		if(head == null) {
			return false;
		}
		
		Nodee slow = head;
		Nodee fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			
			if(slow == fast) {
				return true;
			}
		}
		
		return false;
	}

}

class Nodee {
	int data;
	Nodee next;
	
	public Nodee(int data) {
		this.data = data;
		this.next = null;
	}
}