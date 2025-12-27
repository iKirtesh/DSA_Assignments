package day9_practice;

public class BinarySearchTree {

	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		
		bst.addToTree(50);
		bst.addToTree(30);
		bst.addToTree(70);
		bst.addToTree(20);
		bst.addToTree(40);
		bst.addToTree(60);
		bst.addToTree(55);
		bst.addToTree(80);
		
		bst.inOrder(bst.root);

	}
	
	Node root;
	
	public void addToTree(int data) {
		Node newNode = new Node(data);
		
		if(root == null) {
			root = newNode;
		}
		else {
			Node current = root;
			while(true) {
				if(data < current.data) {
					if(current.left == null) {
						current.left = newNode;
						break;
					}
					else {
						current = current.left;
					}
				}
				else {
					if(current.right == null) {
						current.right = newNode;
						return;
					}
					else {
						current = current.right;
					}
				}
			}
		}
	}
	
	public void inOrder(Node root) {
		if(root == null) {
			return;
		}
		
		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);
	}

}

class Node {
	int data;
	Node left;
	Node right;
	
	public Node(int data) {
		this.data = data;
		this.left = null;
		this.right = null;
	}
}
