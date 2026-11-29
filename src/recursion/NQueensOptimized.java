package recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NQueensOptimized {
    private int n;
    private int[] board;
    private boolean[] colUsed;
    private boolean[] diag1Used;
    private boolean[] diag2Used;
    private boolean[][] forbidden;
    private List<int[]> solutions;

    public NQueensOptimized(int n) {
        this.n = n;
        this.board = new int[n];
        this.colUsed = new boolean[n];
        this.diag1Used = new boolean[2 * n - 1];
        this.diag2Used = new boolean[2 * n - 1];
        this.forbidden = new boolean[n][n];
        this.solutions = new ArrayList<>();
    }

    public void setForbidden(int r, int c) {
        if (r >= 0 && r < n && c >= 0 && c < n) {
            forbidden[r][c] = true;
        }
    }

    public boolean solve(int row, boolean findFirstOnly) {
        if (row == n) {
            solutions.add(board.clone());
            return true;
        }

        for (int col = 0; col < n; col++) {
            if (forbidden[row][col]) {
                continue;
            }

            int d1 = row - col + (n - 1);
            int d2 = row + col;

            if (!colUsed[col] && !diag1Used[d1] && !diag2Used[d2]) {
                board[row] = col;
                colUsed[col] = true;
                diag1Used[d1] = true;
                diag2Used[d2] = true;

                boolean found = solve(row + 1, findFirstOnly);
                if (found && findFirstOnly) {
                    return true;
                }

                colUsed[col] = false;
                diag1Used[d1] = false;
                diag2Used[d2] = false;
            }
        }

        return false;
    }

    public List<int[]> getSolutions() {
        return solutions;
    }

    public void printSolutions() {
        System.out.println("Total solutions: " + solutions.size());
        for (int s = 0; s < solutions.size(); s++) {
            System.out.println("Solution " + (s + 1) + ":");
            int[] sol = solutions.get(s);
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if (sol[r] == c) {
                        System.out.print("Q ");
                    } else if (forbidden[r][c]) {
                        System.out.print("X ");
                    } else {
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N for Optimized N-Queens (default 4): ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 4;

        NQueensOptimized solver = new NQueensOptimized(n);
        solver.solve(0, false);
        solver.printSolutions();

        System.out.println("Demonstrating N-Queens with Forbidden Square at (0, 1):");
        NQueensOptimized forbiddenSolver = new NQueensOptimized(n);
        forbiddenSolver.setForbidden(0, 1);
        forbiddenSolver.solve(0, false);
        forbiddenSolver.printSolutions();
    }
}
