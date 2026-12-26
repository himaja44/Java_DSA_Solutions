
import java.util.*;

public class Krushkal'sAlgorithm {

    static class Edge {
        int u;
        int v;
        int weight;

        Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    static class DSU {

        int[] parent;
        int[] size;

        DSU(int n) {

            parent = new int[n];
            size = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int node) {

            if (parent[node] != node) {
                parent[node] = find(parent[node]);
            }

            return parent[node];
        }

        void union(int u, int v) {

            int parentU = find(u);
            int parentV = find(v);

            if (parentU == parentV) {
                return;
            }

            if (size[parentU] < size[parentV]) {
                parent[parentU] = parentV;
                size[parentV] += size[parentU];
            } else {
                parent[parentV] = parentU;
                size[parentU] += size[parentV];
            }
        }
    }

    static void kruskal(int vertices, ArrayList<Edge> edges) {

        edges.sort((a, b) -> Integer.compare(a.weight, b.weight));

        DSU dsu = new DSU(vertices);

        int totalWeight = 0;
        int edgeCount = 0;

        System.out.println("Minimum Spanning Tree:");

        for (Edge edge : edges) {

            int parentU = dsu.find(edge.u);
            int parentV = dsu.find(edge.v);

            if (parentU != parentV) {

                dsu.union(edge.u, edge.v);

                System.out.println(
                    edge.u + " - " + edge.v + " : " + edge.weight
                );

                totalWeight += edge.weight;
                edgeCount++;

                if (edgeCount == vertices - 1) {
                    break;
                }
            }
        }

        if (edgeCount != vertices - 1) {
            System.out.println("Graph is disconnected. MST does not exist.");
        } else {
            System.out.println("Total MST Weight: " + totalWeight);
        }
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 4));
        edges.add(new Edge(0, 2, 3));
        edges.add(new Edge(1, 2, 1));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(2, 3, 4));
        edges.add(new Edge(3, 4, 2));
        edges.add(new Edge(2, 4, 5));

        kruskal(vertices, edges);
    }
}
