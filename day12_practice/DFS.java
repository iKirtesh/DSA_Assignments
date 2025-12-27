package day12_practice;

import java.util.ArrayList;
import java.util.List;

public class DFS {
	public static void main(String[] args) {
		Graph graph = new Graph(5);
		graph.addEdge(0, 1);
		graph.addEdge(0, 2);
		graph.addEdge(0, 3);
		graph.addEdge(2, 3);
		graph.addEdge(1, 3);
		graph.addEdge(3, 4);
		graph.display();
		graph.dfs(0);
	}
}

class Graph {
	private int noOfVertices;
	private List<List<Integer>> adjacencyList = new ArrayList<>();
	
	public Graph(int noOfVertices) {
		this.noOfVertices = noOfVertices;
		for(int i = 0 ; i < noOfVertices ; i++) {
			adjacencyList.add(new ArrayList<>());
		}
	}

	public void addEdge(int source, int destination) {
		adjacencyList.get(source).add(destination);
		adjacencyList.get(destination).add(source);
	}
	
	public void display() {
		for(int i = 0 ; i < noOfVertices ; i++) {
			System.out.print(i + " -> ");
			for(int neighbour : adjacencyList.get(i)) {
				System.out.print(neighbour + " ");
			}
			System.out.println();
		}
	}

	public void dfs(int startVertex) {
		System.out.println("DFS Traversal: ");
		boolean[] visited = new boolean[noOfVertices];
		dfsHelper(startVertex, visited);		
	}

	private void dfsHelper(int vertex, boolean[] visited) {
		visited[vertex] = true;
		System.out.print(vertex + " ");
		
		for(int neighbour : adjacencyList.get(vertex)) {
			if(!visited[neighbour]) {
				dfsHelper(neighbour, visited);
			}
		}
		
	}
	
	
}
 