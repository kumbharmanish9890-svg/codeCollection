import java.util.*;

class Graph {
    private int vertices;
    private Map<Integer, List<Integer>> adj;

    public Graph() {
        this.vertices = 0;
        this.adj = new HashMap<>();
    }

    public void addVertex(int v) {
        if (!adj.containsKey(v)) {
            adj.put(v, new ArrayList<>());
            vertices++;
        }
    }

    public void removeVertex(int v) {
        if (!adj.containsKey(v)) return;

        adj.remove(v);
        vertices--;

        for (int key : adj.keySet()) {
            adj.get(key).remove(Integer.valueOf(v));
        }
    }

    public void addEdge(int src, int dest) {
        addVertex(src);
        addVertex(dest);

        adj.get(src).add(dest);
        adj.get(dest).add(src);
    }

    public void removeEdge(int src, int dest) {
        if (adj.containsKey(src))
            adj.get(src).remove(Integer.valueOf(dest));

        if (adj.containsKey(dest))
            adj.get(dest).remove(Integer.valueOf(src));
    }

    public void display() {
        System.out.println("Graph Adjacency List:");

        for (int v : adj.keySet()) {
            System.out.println(v + " -> " + adj.get(v));
        }
    }

    public void dfsRecursive(int start) {
        Set<Integer> visited = new HashSet<>();

        System.out.print("DFS (Recursive): ");
        dfsUtil(start, visited);
        System.out.println();
    }

    private void dfsUtil(int node, Set<Integer> visited) {
        visited.add(node);
        System.out.print(node + " ");

        for (int neighbor : adj.get(node)) {
            if (!visited.contains(neighbor)) {
                dfsUtil(neighbor, visited);
            }
        }
    }

    public void dfsIterative(int start) {
        Set<Integer> visited = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        stack.push(start);
        System.out.print("DFS (Iterative): ");

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited.contains(node)) {
                visited.add(node);
                System.out.print(node + " ");

                for (int neighbor : adj.get(node)) {
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }

    public boolean isConnected(int start) {
        Set<Integer> visited = new HashSet<>();

        dfsUtil(start, visited);

        return visited.size() == vertices;
    }

    public boolean hasCycle() {
        Set<Integer> visited = new HashSet<>();

        for (int vertex : adj.keySet()) {
            if (!visited.contains(vertex)) {
                if (detectCycleDFS(vertex, -1, visited))
                    return true;
            }
        }
        return false;
    }

    private boolean detectCycleDFS(int current, int parent,
                                   Set<Integer> visited) {
        visited.add(current);

        for (int neighbor : adj.get(current)) {
            if (!visited.contains(neighbor)) {
                if (detectCycleDFS(neighbor, current, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }
}

public class FullDFSProgram {
    public static void main(String[] args) {

		System.out.println("Name : Manish Prakash Kumbhar");
		System.out.println("Roll No : 23\n");

        Graph graph = new Graph();

        graph.addEdge(0, 1);
        graph.addEdge(1, 4);
        graph.addEdge(2, 0);
        graph.addEdge(2, 4);
        graph.addEdge(3, 2);
        graph.addEdge(4, 3);
        graph.addEdge(4, 0);

        graph.display();

        graph.dfsRecursive(0);
        graph.dfsIterative(0);

        System.out.println("Is Graph Connected? "
                           + graph.isConnected(0));

        System.out.println("Does Graph Have a Cycle? "
                           + graph.hasCycle());

        graph.removeEdge(0, 2);
        graph.removeVertex(4);

        System.out.println("After modification:");
        graph.display();
    }
}