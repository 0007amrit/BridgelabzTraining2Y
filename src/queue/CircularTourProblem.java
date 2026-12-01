package queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CircularTourProblem {
    public static int findStartingPump(int[] petrol, int[] distance) {
        if (petrol == null || distance == null || petrol.length == 0 || petrol.length != distance.length) {
            return -1;
        }

        int n = petrol.length;
        Queue<Integer> tourQueue = new LinkedList<>();
        int start = 0;
        int nextPump = 0;
        int currentSurplus = 0;

        while (tourQueue.size() < n && start < n) {
            int idx = nextPump % n;
            tourQueue.offer(idx);
            currentSurplus += petrol[idx] - distance[idx];
            nextPump++;

            while (currentSurplus < 0 && !tourQueue.isEmpty()) {
                int removed = tourQueue.poll();
                currentSurplus -= (petrol[removed] - distance[removed]);
                start = removed + 1;
                if (start >= n) {
                    return -1;
                }
            }
        }

        return tourQueue.size() == n ? start : -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of petrol pumps: ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 0;

        int[] petrol;
        int[] distance;
        if (n > 0) {
            petrol = new int[n];
            distance = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("Enter petrol and distance for pump " + i + ": ");
                petrol[i] = scanner.nextInt();
                distance[i] = scanner.nextInt();
            }
        } else {
            petrol = new int[]{4, 6, 7, 4};
            distance = new int[]{6, 5, 3, 5};
        }

        int startPoint = findStartingPump(petrol, distance);
        if (startPoint != -1) {
            System.out.println("Starting pump index to complete circular tour: " + startPoint);
        } else {
            System.out.println("No circular tour is possible (-1).");
        }
    }
}
