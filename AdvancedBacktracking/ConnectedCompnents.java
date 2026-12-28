
import java.util.*;

public class ConnectedComponents {

    static int[] parent;
    static int[] size;

    static void initialize(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
    }

    public static void main(String[] args) {

        int vertices = 8;

        int[][] edges = {
            {0, 1},
            {1, 2},
            {3, 4},
            {6, 7}
        };

        initialize(vertices);

        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }

        Set<Integer> components = new HashSet<>();

        for (int i = 0; i < vertices; i++) {
            components.add(find(i));
        }

        System.out.println("Connected Components: " + components.size());
    }
}
