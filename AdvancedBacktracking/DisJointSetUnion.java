
import java.util.*;

public class DisJointSetUnion {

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
        if (parent[x] == x) {
            return x;
        }

        parent[x] = find(parent[x]);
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

        int n = 5;

        initialize(n);

        union(0, 1);
        union(1, 2);
        union(3, 4);

        System.out.println(find(0) == find(2));
        System.out.println(find(0) == find(4));
        System.out.println(find(3) == find(4));
    }
}
