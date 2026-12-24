
public class FloydWarshall {

    static final long INF = Long.MAX_VALUE / 4;

    static void floydWarshall(long[][] distance, int vertices) {

        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (distance[i][k] != INF &&
                        distance[k][j] != INF) {

                        long newDistance =
                            distance[i][k] + distance[k][j];

                        if (newDistance < distance[i][j]) {
                            distance[i][j] = newDistance;
                        }
                    }
                }
            }
        }

        // Check for negative cycle
        for (int i = 0; i < vertices; i++) {

            if (distance[i][i] < 0) {
                System.out.println("Negative weight cycle detected");
                return;
            }
        }

        System.out.println("All-Pairs Shortest Distances:");

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (distance[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(distance[i][j] + " ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int vertices = 4;

        long[][] distance = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };

        floydWarshall(distance, vertices);
    }
}
