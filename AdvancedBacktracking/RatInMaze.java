
public class RatInMaze {

    static void solve(int[][] maze, int row, int col,
                      int n, boolean[][] visited, String path) {

        if (row == n - 1 && col == n - 1) {
            System.out.println(path);
            return;
        }

        visited[row][col] = true;

        // Down
        if (isSafe(maze, row + 1, col, n, visited)) {
            solve(maze, row + 1, col, n, visited, path + "D");
        }

        // Left
        if (isSafe(maze, row, col - 1, n, visited)) {
            solve(maze, row, col - 1, n, visited, path + "L");
        }

        // Right
        if (isSafe(maze, row, col + 1, n, visited)) {
            solve(maze, row, col + 1, n, visited, path + "R");
        }

        // Up
        if (isSafe(maze, row - 1, col, n, visited)) {
            solve(maze, row - 1, col, n, visited, path + "U");
        }

        visited[row][col] = false;
    }

    static boolean isSafe(int[][] maze, int row, int col,
                          int n, boolean[][] visited) {

        return row >= 0 && row < n &&
               col >= 0 && col < n &&
               maze[row][col] == 1 &&
               !visited[row][col];
    }

    public static void main(String[] args) {

        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };

        int n = maze.length;
        boolean[][] visited = new boolean[n][n];

        if (maze[0][0] == 0 || maze[n - 1][n - 1] == 0) {
            System.out.println("No path exists");
        } else {
            System.out.println("Possible paths:");
            solve(maze, 0, 0, n, visited, "");
        }
    }
}
