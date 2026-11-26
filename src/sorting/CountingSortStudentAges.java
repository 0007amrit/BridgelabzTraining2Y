package sorting;

import java.util.Scanner;

public class CountingSortStudentAges {
    public static void countingSort(int[] ages) {
        int n = ages.length;
        if (n <= 1) {
            return;
        }

        int minAge = 10;
        int maxAge = 18;

        for (int i = 0; i < n; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
            }
            if (ages[i] > maxAge) {
                maxAge = ages[i];
            }
        }

        int range = maxAge - minAge + 1;
        int[] count = new int[range];
        int[] output = new int[n];

        for (int i = 0; i < n; i++) {
            count[ages[i] - minAge]++;
        }

        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            output[count[ages[i] - minAge] - 1] = ages[i];
            count[ages[i] - minAge]--;
        }

        for (int i = 0; i < n; i++) {
            ages[i] = output[i];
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
        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        int[] ages = new int[n];
        System.out.println("Enter student ages (10-18):");
        for (int i = 0; i < n; i++) {
            ages[i] = scanner.nextInt();
        }

        System.out.print("Original ages: ");
        printArray(ages);

        countingSort(ages);

        System.out.print("Sorted ages: ");
        printArray(ages);
    }
}
