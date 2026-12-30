
import java.util.*;

public class KosarajuAlgorithm {

    static void dfs(int node, ArrayList<ArrayList<Integer>> graph,
                    boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, stack);
            }
        }

        stack.push(node);
    }

    static void reverseDfs(int node,
                           ArrayList<ArrayList<Integer>> reversedGraph,
                           boolean[] visited) {

        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : reversedGraph.get(node)) {
            if (!visited[neighbor]) {
                reverseDfs(neighbor, reversedGraph, visited);
            }
        }
    }

    static void kosaraju(int vertices,
                         ArrayList<ArrayList<Integer>> graph) {

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        // First DFS: store finishing order
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, graph, visited, stack);
            }
        }

        // Reverse the graph
        ArrayList<ArrayList<Integer>> reversedGraph =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            reversedGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < vertices; i++) {
            for (int neighbor : graph.get(i)) {
                reversedGraph.get(neighbor).add(i);
            }
        }

        // Second DFS on reversed graph
        Arrays.fill(visited, false);

        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                count++;

                System.out.print("SCC " + count + ": ");
                reverseDfs(node, reversedGraph, visited);
                System.out.println();
            }
        }

        System.out.println("Total SCCs: " + count);
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(1).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(4);
        graph.get(4).add(3);

        kosaraju(vertices, graph);
    }
}
