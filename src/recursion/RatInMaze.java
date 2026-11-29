package recursion;

import java.util.Scanner;

public class RatInMaze {
    public static boolean isSafe(int[][] maze, int x, int y, int n, int[][] sol) {
        return (x >= 0 && x < n && y >= 0 && y < n && maze[x][y] == 1 && sol[x][y] == 0);
    }

    public static boolean solveMazeUtil(int[][] maze, int x, int y, int n, int[][] sol) {
        if (x == n - 1 && y == n - 1 && maze[x][y] == 1) {
            sol[x][y] = 1;
            return true;
        }

        if (isSafe(maze, x, y, n, sol)) {
            sol[x][y] = 1;

            if (solveMazeUtil(maze, x + 1, y, n, sol)) {
                return true;
            }

            if (solveMazeUtil(maze, x, y + 1, n, sol)) {
                return true;
            }

            if (solveMazeUtil(maze, x - 1, y, n, sol)) {
                return true;
            }

            if (solveMazeUtil(maze, x, y - 1, n, sol)) {
                return true;
            }

            sol[x][y] = 0;
            return false;
        }

        return false;
    }

    public static void printSolution(int[][] sol, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(sol[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter maze size N: ");
        int n = 4;
        int[][] maze = null;

        if (scanner.hasNextInt()) {
            n = scanner.nextInt();
            maze = new int[n][n];
            System.out.println("Enter maze matrix (1 for open path, 0 for obstacle):");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    maze[i][j] = scanner.nextInt();
                }
            }
        } else {
            n = 4;
            int[][] sample = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {0, 1, 0, 0},
                {1, 1, 1, 1}
            };
            maze = sample;
        }

        int[][] sol = new int[n][n];
        if (solveMazeUtil(maze, 0, 0, n, sol)) {
            System.out.println("Path found:");
            printSolution(sol, n);
        } else {
            System.out.println("No path found.");
        }
    }
}
