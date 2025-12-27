package day5_practice;

import java.util.Scanner;

public class LinearQueue {
	private int maxSize;
	private int front;
	private int rear;
	private int arr[];
	
	public LinearQueue(int size) {
		this.maxSize = size;
		this.arr = new int[maxSize];
		this.front = 0;
		this.rear = -1;
	}
	
	public void enqueue(int element) {
		if(isFull()) {
			System.out.println("Queue is Full, cannot add elements..!!");
			return;
		}
		arr[++rear] = element;
	}
	
	public int dequeue() {
		if(isEmpty()) {
			System.out.println("Queue is empty, cannot dequeue element..!!");
			return -1;
		}
		return arr[front++];
	}
	
	public boolean isEmpty() {
		return front > rear;
	}
	
	public boolean isFull() {
		return rear == maxSize - 1;
	}
	
	public int peek() {
		return arr[front];
	}

	public void display() {
		for(int i = front ; i <= rear ; i++) {
			System.out.print(arr[i] + " ");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinearQueue queue = new LinearQueue(5);
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		
		queue.display();
		System.out.println();
		
		queue.dequeue();
		
		queue.display();
		System.out.println();
		
		queue.enqueue(40);
		queue.enqueue(50);
		
		queue.display();
		System.out.println();
		
		queue.enqueue(60);
		
		System.out.println(queue.peek());
		
		queue.dequeue();
		queue.dequeue();
		queue.dequeue();
		queue.dequeue();
		queue.dequeue();
		
		
		sc.close();

	}

}
