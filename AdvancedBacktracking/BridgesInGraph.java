
import java.util.*;

public class BridgesInGraph {

    static int timer = 0;

    static void dfs(int node, int parent,
                    ArrayList<ArrayList<Integer>> graph,
                    boolean[] visited,
                    int[] discovery,
                    int[] low) {

        visited[node] = true;

        discovery[node] = low[node] = timer++;

        for (int neighbor : graph.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (!visited[neighbor]) {

                dfs(neighbor, node, graph,
                    visited, discovery, low);

                low[node] = Math.min(low[node], low[neighbor]);

                if (low[neighbor] > discovery[node]) {
                    System.out.println(
                        "Bridge: " + node + " - " + neighbor
                    );
                }

            } else {

                low[node] = Math.min(
                    low[node], discovery[neighbor]
                );
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        int[][] edges = {
            {0, 1},
            {1, 2},
            {2, 0},
            {1, 3},
            {3, 4}
        };

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[vertices];
        int[] discovery = new int[vertices];
        int[] low = new int[vertices];

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, -1, graph, visited,
                    discovery, low);
            }
        }
    }
}
