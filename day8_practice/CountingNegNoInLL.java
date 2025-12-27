package day8_practice;

public class CountingNegNoInLL {

	public static void main(String[] args) {
		LinkedListt list = new LinkedListt();
		list.add(10);
		list.add(-20);
		list.add(30);
		list.add(-40);
		list.add(50);
		
		int result = CountingNegNoInLL.countOfNegativeNo(list.head);
		System.out.println("Count of negative nos.: " + result);
	}
	
	Node head;
	
	public static int countOfNegativeNo(Nodeee head) {
		int count = 0;
		Nodeee current = head;
		while(current != null) {
			if(current.data < 0) {
				count++;
			}
			current = current.next;
		}
		return count;
	}
}


class Nodeee {
	int data;
	Nodeee next;
	
	public Nodeee(int data) {
		this.data = data;
		this.next = null;
	}
}

class LinkedListt {
	Nodeee head;
	
	Nodeee newNode = new Nodeee(10);
	
	
	public void add(int data) {
		if(head == null) {
			head = newNode;
			return;
		}
		Nodeee temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
//		System.out.println("Added to Linkedlist: " + newNode.data);
	}
	
	
	public void display() {
		Nodeee temp = head;
		while(temp.next != null) {
			System.out.println(temp.data + "->");
		}
	}
}
