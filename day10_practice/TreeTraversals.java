package day10_practice;

import java.util.ArrayDeque;
import java.util.Deque;

public class TreeTraversals {

	public static void main(String[] args) {
		TreeTraversals tree = new TreeTraversals();
		tree.addToTree(50);
		tree.addToTree(30);
		tree.addToTree(70);
		tree.addToTree(20);
		tree.addToTree(40);
		tree.addToTree(60);
		tree.addToTree(80);
		tree.addToTree(55);
		tree.inOrder();
		
		System.out.println();
		tree.preOrder();
		
		System.out.println();
		tree.postOrder();
		
		System.out.println();
		System.out.println();
		System.out.println("Minimum element: " + tree.findMinimum());
		System.out.println("Maximum element: " + tree.findMaximum());
		System.out.println("Smallest element is: " + tree.findKthSmallest(3));
		System.out.println("Height of the Tree is: " + tree.heightOfBinaryTree());
	}
	
	Nodee root;
	
	private void addToTree(int data) {
		Nodee newNode = new Nodee(data);
		
		if(root == null) {
			root = newNode;
		}
		else {
			Nodee current = root;
			Nodee parent = null;
			while(null != current) {
				parent = current;
				if(data < current.data) {
					current = current.left;
				}
				else {
					current = current.right;
				}
			}
			
			if(data < parent.data) {
				parent.left = newNode;
			}
			else {
				parent.right = newNode;
			}
		}
		
	}
	
	public void inOrder() {
		inOrder(root);
	}
	
	public void inOrder(Nodee root) {
		if(root == null) return;
		
		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);
	}
	
	public void inOrderIter(Nodee root) {
		Deque<Nodee> stack = new ArrayDeque<>();
		
		Nodee current = root;
		
		while(current != null || !stack.isEmpty()) {
			while(current != null) {
				stack.push(current);
				current = current.left;
			}
			
			current = stack.pop();
			System.out.print(current.data + " ");
			current = current.right;
		}
	}
	
	public void preOrder() {
		preOrder(root);
	}
	
	public void preOrder(Nodee root) {
		if(root == null) return;
		
		System.out.print(root.data + " ");
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public void postOrder() {
		postOrder(root);
	}
	
	public void postOrder(Nodee root) {
		if(root == null) return;
		
		preOrder(root.left);
		preOrder(root.right);
		System.out.print(root.data + " ");
	}
	
	public int findMinimum() {
		return findMinimum(root);
	}
	
	public int findMinimum(Nodee root) {
		Nodee current = root;
		
		while(current.left != null) {
			current = current.left;
		}
		
		return current.data;
	}
	
	public int findMaximum() {
		return findMaximum(root);
	}
	
	public int findMaximum(Nodee root) {
		Nodee current = root;
		
		while(current.right != null) {
			current = current.right;
		}
		
		return current.data;
	}
	
	public int findKthSmallest(int k) {
		Deque<Nodee> stack = new ArrayDeque<>();
		
		Nodee current = root;
		int count = 0;
		
		while(current != null || !stack.isEmpty()) {
			while(current != null) {
				stack.push(current);
				current = current.left;
			}
			
			current = stack.pop();
			count++;
			if(count == k) return current.data;
			current = current.right;
		}
		
		return -1;
	}
	
	public int heightOfBinaryTree() {
		return heightOfBinaryTree(root);
	}
	
	public int heightOfBinaryTree(Nodee root) {
		if(root == null) return -1;
		
		int leftHeight = heightOfBinaryTree(root.left);
		int rightHeight = heightOfBinaryTree(root.right);
		
		return 1 + Math.max(leftHeight, rightHeight);
	}
	

}

class Nodee {
	int data;
	Nodee left;
	Nodee right;
	
	public Nodee(int data) {
		this.data = data;
		this.left = null;
		this.right = null;
	}
	
	
}