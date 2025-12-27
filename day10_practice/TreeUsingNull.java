package day10_practice;

public class TreeUsingNull {

	public static void main(String[] args) {
		TreeUsingNull tree = new TreeUsingNull();
		tree.addToTree(50);
		tree.addToTree(30);
		tree.addToTree(70);
		tree.addToTree(20);
		tree.addToTree(40);
		tree.addToTree(60);
		tree.addToTree(80);
		tree.addToTree(55);
		tree.inOrder();

	}
	
	Node root;
	
	public void addToTree(int data) {
		Node newNode = new Node(data);
		
		if(root == null) {
			root = newNode;
		}
		else {
			Node current = root;
			Node parent = null;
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
	
	public void inOrder(Node root) {
		if(root == null) return;
		
		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);
	}

}

class Node{
	int data;
	Node left;
	Node right;
	
	public Node(int data) {
		this.data = data;
		this.left = null;
		this.right = null;
	}
}
