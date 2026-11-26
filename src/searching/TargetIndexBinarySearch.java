package searching;

import java.util.Arrays;
import java.util.Scanner;

public class TargetIndexBinarySearch {
    public static int binarySearchTarget(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter target number: ");
        int target = scanner.nextInt();

        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

        int index = binarySearchTarget(arr, target);
        if (index != -1) {
            System.out.println("Target " + target + " found at index " + index + " in sorted array.");
        } else {
            System.out.println("Target not found (-1).");
        }
    }
}
