package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class NQueens {
    public static boolean isSafe(int[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        int i = row - 1;
        int j = col - 1;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 1) {
                return false;
            }
            i--;
            j--;
        }

        i = row - 1;
        j = col + 1;
        while (i >= 0 && j < n) {
            if (board[i][j] == 1) {
                return false;
            }
            i--;
            j++;
        }

        return true;
    }

    public static boolean solveNQueens(int[][] board, int row, int n, ArrayList<int[][]> solutions) {
        if (row >= n) {
            int[][] copy = new int[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    copy[i][j] = board[i][j];
                }
            }
            solutions.add(copy);
            return true;
        }

        boolean foundSolution = false;
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 1;
                if (solveNQueens(board, row + 1, n, solutions)) {
                    foundSolution = true;
                }
                board[row][col] = 0;
            }
        }

        return foundSolution;
    }

    public static void printBoard(int[][] board, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] == 1 ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N (board size): ");
        int n = scanner.nextInt();

        int[][] board = new int[n][n];
        ArrayList<int[][]> solutions = new ArrayList<>();

        solveNQueens(board, 0, n, solutions);

        if (solutions.isEmpty()) {
            System.out.println("No solution exists for N = " + n);
        } else {
            System.out.println("Total solutions found: " + solutions.size());
            for (int s = 0; s < solutions.size(); s++) {
                System.out.println("Solution " + (s + 1) + ":");
                printBoard(solutions.get(s), n);
            }
        }
    }
}
