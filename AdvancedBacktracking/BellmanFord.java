
import java.util.*;

public class BellmanFord {

    static class Edge {
        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    static void bellmanFord(int vertices, ArrayList<Edge> edges,
                            int source) {

        long[] distance = new long[vertices];

        Arrays.fill(distance, Long.MAX_VALUE);

        distance[source] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i < vertices; i++) {

            boolean updated = false;

            for (Edge edge : edges) {

                if (distance[edge.source] != Long.MAX_VALUE) {

                    long newDistance =
                        distance[edge.source] + edge.weight;

                    if (newDistance < distance[edge.destination]) {

                        distance[edge.destination] = newDistance;
                        updated = true;
                    }
                }
            }

            if (!updated) {
                break;
            }
        }

        // Check for negative weight cycle
        for (Edge edge : edges) {

            if (distance[edge.source] != Long.MAX_VALUE &&
                distance[edge.source] + edge.weight <
                distance[edge.destination]) {

                System.out.println("Negative weight cycle detected");
                return;
            }
        }

        System.out.println("Shortest distances from source " + source);

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == Long.MAX_VALUE) {
                System.out.println(i + " -> Unreachable");
            } else {
                System.out.println(i + " -> " + distance[i]);
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 4;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 4));
        edges.add(new Edge(0, 2, 5));
        edges.add(new Edge(1, 2, -2));
        edges.add(new Edge(1, 3, 6));
        edges.add(new Edge(2, 3, 3));

        bellmanFord(vertices, edges, 0);
    }
}
