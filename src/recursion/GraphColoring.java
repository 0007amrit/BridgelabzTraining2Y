package recursion;

import java.util.Scanner;

public class GraphColoring {
    public static boolean isSafe(int vertex, int[][] graph, int[] color, int c) {
        for (int i = 0; i < graph.length; i++) {
            if (graph[vertex][i] == 1 && color[i] == c) {
                return false;
            }
        }
        return true;
    }

    public static boolean graphColoringUtil(int[][] graph, int m, int[] color, int vertex) {
        if (vertex == graph.length) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(vertex, graph, color, c)) {
                color[vertex] = c;

                if (graphColoringUtil(graph, m, color, vertex + 1)) {
                    return true;
                }

                color[vertex] = 0;
            }
        }

        return false;
    }

    public static boolean graphColoring(int[][] graph, int m) {
        int v = graph.length;
        int[] color = new int[v];

        if (!graphColoringUtil(graph, m, color, 0)) {
            System.out.println("No solution exists with " + m + " colors.");
            return false;
        }

        System.out.println("Assigned colors:");
        for (int i = 0; i < v; i++) {
            System.out.println("Vertex " + i + " -> Color " + color[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] graph = {
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0}
        };

        System.out.print("Enter number of colors: ");
        int m = scanner.hasNextInt() ? scanner.nextInt() : 3;

        graphColoring(graph, m);
    }
}
