package searching;

import java.util.Scanner;

public class FirstMissingPositiveLinearSearch {
    public static int findFirstMissingPositive(int[] arr) {
        int n = arr.length;
        boolean[] present = new boolean[n + 2];
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0 && arr[i] <= n + 1) {
                present[arr[i]] = true;
            }
        }
        for (int i = 1; i <= n + 1; i++) {
            if (!present[i]) {
                return i;
            }
        }
        return 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of integers: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int missing = findFirstMissingPositive(arr);
        System.out.println("First missing positive integer: " + missing);
    }
}
