package string.level2;

import java.util.Scanner;

public class StudentVoteCheck {
    public static int[] generateAges(int n) {
        int[] ages = new int[n];
        for (int i = 0; i < n; i++) {
            ages[i] = 10 + (int) (Math.random() * 80);
        }
        return ages;
    }

    public static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);
            if (ages[i] < 0) {
                result[i][1] = "false";
            } else if (ages[i] >= 18) {
                result[i][1] = "true";
            } else {
                result[i][1] = "false";
            }
        }
        return result;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-10s %-15s%n", "Age", "Can Vote");
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%-10s %-15s%n", table[i][0], table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students (e.g. 10): ");
        int n = scanner.nextInt();
        int[] ages = new int[n];
        System.out.println("Enter ages of " + n + " students (or -1 to auto-generate): ");
        int first = scanner.nextInt();
        if (first == -1) {
            ages = generateAges(n);
        } else {
            ages[0] = first;
            for (int i = 1; i < n; i++) {
                ages[i] = scanner.nextInt();
            }
        }

        String[][] table = checkVotingEligibility(ages);
        displayTable(table);
    }
}
