
import java.util.*;

public class NumberOfProvinces {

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

        int[][] graph = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 1}
        };

        int n = graph.length;

        initialize(n);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (graph[i][j] == 1) {
                    union(i, j);
                }
            }
        }

        Set<Integer> provinces = new HashSet<>();

        for (int i = 0; i < n; i++) {
            provinces.add(find(i));
        }

        System.out.println("Number of Provinces: " + provinces.size());
    }
}
