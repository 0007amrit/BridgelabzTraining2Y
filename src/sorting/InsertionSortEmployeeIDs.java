package sorting;

import java.util.Scanner;

public class InsertionSortEmployeeIDs {
    public static void insertionSort(int[] employeeIds) {
        int n = employeeIds.length;
        for (int i = 1; i < n; i++) {
            int key = employeeIds[i];
            int j = i - 1;
            while (j >= 0 && employeeIds[j] > key) {
                employeeIds[j + 1] = employeeIds[j];
                j--;
            }
            employeeIds[j + 1] = key;
        }
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();
        int[] employeeIds = new int[n];
        System.out.println("Enter employee IDs:");
        for (int i = 0; i < n; i++) {
            employeeIds[i] = scanner.nextInt();
        }

        System.out.print("Original IDs: ");
        printArray(employeeIds);

        insertionSort(employeeIds);

        System.out.print("Sorted IDs: ");
        printArray(employeeIds);
    }
}
