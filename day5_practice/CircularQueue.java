package day5_practice;

public class CircularQueue {
	
	private int maxSize;
	private int front;
	private int rear;
	private int arr[];
	private int count;
	
	public CircularQueue(int size) {
		this.maxSize = size;
		this.arr = new int[maxSize];
		this.front = 0;
		this.rear = -1;
		this.count = 0;
	}
	
	public void enqueue(int element) {
		if(isFull()) {
			System.out.println("Queue is Full, cannot add elements..!!");
			return;
		}
		rear = (rear + 1) % maxSize;
		arr[rear] = element;
		count++;
	}
	
	public int dequeue() {
		if(isEmpty()) {
			System.out.println("Queue is empty, cannot dequeue element..!!");
			return -1;
		}
		int element = arr[front];
		front = (front + 1) % maxSize;
		count--;
		return element;
	}
	
	public boolean isEmpty() {
		return count == 0;
	}
	
	public boolean isFull() {
		return count == maxSize;
	}
	
	public int peek() {
		return arr[front];
	}

	public void display() {
		int i = front;
		int currentCount = 0;
		
		if(isEmpty()) {
			System.out.println("Queue is empty, cannot display elements..!!!");
			return;
		}
		
		while(currentCount < count) {
			System.out.println(arr[i] + " ");
			i = (i + 1) % maxSize;
			currentCount++;
		}
		System.out.println();
	}

	public static void main(String[] args) {
		CircularQueue queue = new CircularQueue(5);
		
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		queue.enqueue(40);
		queue.enqueue(50);
		
		queue.display();
		
		queue.enqueue(60);
		
		queue.dequeue();
		queue.dequeue();
		
		queue.display();
		
		queue.dequeue();
		queue.dequeue();
		queue.dequeue();
		queue.dequeue();

	}

}
