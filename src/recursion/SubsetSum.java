package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class SubsetSum {
    public static boolean subsetSum(int[] numbers, int target, int index, int currentSum, ArrayList<Integer> solution) {
        if (currentSum == target) {
            System.out.println("Subset found: " + solution);
            return true;
        }

        if (currentSum > target || index >= numbers.length) {
            return false;
        }

        solution.add(numbers[index]);
        if (subsetSum(numbers, target, index + 1, currentSum + numbers[index], solution)) {
            return true;
        }
        solution.remove(solution.size() - 1);

        if (subsetSum(numbers, target, index + 1, currentSum, solution)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = scanner.nextInt();

        ArrayList<Integer> solution = new ArrayList<>();
        boolean found = subsetSum(numbers, target, 0, 0, solution);

        if (!found) {
            System.out.println("No subset found with sum " + target);
        }
    }
}
