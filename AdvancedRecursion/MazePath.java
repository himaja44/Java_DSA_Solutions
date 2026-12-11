
public class MazePath {

    static boolean solve(int[][] maze, int row, int col) {
        int n = maze.length;

        if (row >= n || col >= n || maze[row][col] == 0) {
            return false;
        }

        if (row == n - 1 && col == n - 1) {
            return true;
        }

        maze[row][col] = 0;

        boolean down = solve(maze, row + 1, col);
        boolean right = solve(maze, row, col + 1);

        maze[row][col] = 1;

        return down || right;
    }

    public static void main(String[] args) {
        int[][] maze = {
            {1, 1, 0},
            {0, 1, 0},
            {0, 1, 1}
        };

        if (solve(maze, 0, 0)) {
            System.out.println("Path exists");
        } else {
            System.out.println("No path exists");
        }
    }
}
