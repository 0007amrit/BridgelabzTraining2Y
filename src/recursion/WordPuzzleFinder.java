package recursion;

import java.util.ArrayList;
import java.util.List;

public class WordPuzzleFinder {
    private static final int[] ROW_OFFSET = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] COL_OFFSET = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void findAllPaths(char[][] grid, String target, int row, int col, int index,
                                   boolean[][] visited, List<String> currentPath, List<List<String>> allPaths) {
        if (grid[row][col] != target.charAt(index)) {
            return;
        }

        visited[row][col] = true;
        currentPath.add("(" + row + "," + col + ":" + grid[row][col] + ")");

        if (index == target.length() - 1) {
            allPaths.add(new ArrayList<>(currentPath));
        } else {
            for (int d = 0; d < 8; d++) {
                int nextRow = row + ROW_OFFSET[d];
                int nextCol = col + COL_OFFSET[d];

                if (nextRow >= 0 && nextRow < grid.length && nextCol >= 0 && nextCol < grid[0].length && !visited[nextRow][nextCol]) {
                    findAllPaths(grid, target, nextRow, nextCol, index + 1, visited, currentPath, allPaths);
                }
            }
        }

        visited[row][col] = false;
        currentPath.remove(currentPath.size() - 1);
    }

    public static List<List<String>> searchWord(char[][] grid, String target) {
        List<List<String>> allPaths = new ArrayList<>();
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == target.charAt(0)) {
                    List<String> currentPath = new ArrayList<>();
                    findAllPaths(grid, target, r, c, 0, visited, currentPath, allPaths);
                }
            }
        }

        return allPaths;
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'C', 'A', 'T', 'S'},
            {'O', 'R', 'E', 'A'},
            {'D', 'E', 'A', 'M'},
            {'E', 'L', 'L', 'S'}
        };

        String target = "DREAM";
        List<List<String>> paths = searchWord(grid, target);

        System.out.println("Target Word: " + target);
        System.out.println("Can word be formed? " + (!paths.isEmpty()));
        System.out.println("Total paths found: " + paths.size());

        for (int i = 0; i < paths.size(); i++) {
            System.out.println("Path " + (i + 1) + ": " + String.join(" -> ", paths.get(i)));
        }
    }
}
