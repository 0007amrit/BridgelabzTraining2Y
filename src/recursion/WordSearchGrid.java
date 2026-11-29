package recursion;

import java.util.Scanner;

public class WordSearchGrid {
    public static boolean search(char[][] grid, String word, int row, int col, int index, boolean[][] visited) {
        if (index == word.length()) {
            return true;
        }

        int rows = grid.length;
        int cols = grid[0].length;

        if (row < 0 || row >= rows || col < 0 || col >= cols || visited[row][col] || grid[row][col] != word.charAt(index)) {
            return false;
        }

        visited[row][col] = true;

        if (search(grid, word, row + 1, col, index + 1, visited) ||
            search(grid, word, row - 1, col, index + 1, visited) ||
            search(grid, word, row, col + 1, index + 1, visited) ||
            search(grid, word, row, col - 1, index + 1, visited)) {
            return true;
        }

        visited[row][col] = false;
        return false;
    }

    public static boolean exist(char[][] grid, String word) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == word.charAt(0)) {
                    if (search(grid, word, i, j, 0, visited)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] grid = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };

        System.out.println("Grid:");
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("Enter word to search: ");
        String word = scanner.hasNext() ? scanner.next() : "ABCCED";

        boolean found = exist(grid, word);
        System.out.println("Word \"" + word + "\" found in grid: " + found);
    }
}
