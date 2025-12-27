package day12_practice;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS {

	public static void main(String[] args) {
		Graphs graph = new Graphs(5);
		graph.addEdge(0, 1);
		graph.addEdge(0, 2);
		graph.addEdge(0, 3);
		graph.addEdge(2, 3);
		graph.addEdge(1, 3);
		graph.addEdge(3, 4);
		graph.display();
		
		System.out.println();
		graph.bfs(0);
	}
}

class Graphs {
	private int noOfVertices;
	private List<List<Integer>> adjacencyList = new ArrayList<>();
	
	public Graphs(int noOfVertices) {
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
	
	public void bfs(int startVertex) {
		System.out.println("BFS Traversal: ");
		boolean[] visited = new boolean[noOfVertices];
		Queue<Integer> queue = new LinkedList<>();
		
		visited[startVertex] = true;
		queue.add(startVertex);
		
		while(!queue.isEmpty()) {
			int vertex = queue.remove();
			System.out.print(vertex + " ");
			for(int neighbour : adjacencyList.get(vertex)) {
				if(!visited[neighbour]) {
					visited[neighbour] = true;
					queue.add(neighbour);
				}
			}
		}
	}
}
