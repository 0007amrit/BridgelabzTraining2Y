package string.level2;

import java.util.Scanner;

public class StudentScorecard {
    public static int[][] generateScores(int numStudents) {
        int[][] scores = new int[numStudents][3];
        for (int i = 0; i < numStudents; i++) {
            scores[i][0] = 30 + (int) (Math.random() * 70);
            scores[i][1] = 30 + (int) (Math.random() * 70);
            scores[i][2] = 30 + (int) (Math.random() * 70);
        }
        return scores;
    }

    public static double[][] calculateMetrics(int[][] scores) {
        double[][] metrics = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double avg = Math.round((total / 3.0) * 100.0) / 100.0;
            double percentage = avg;
            metrics[i][0] = total;
            metrics[i][1] = avg;
            metrics[i][2] = percentage;
        }
        return metrics;
    }

    public static String[][] calculateGrades(double[][] metrics) {
        String[][] grades = new String[metrics.length][1];
        for (int i = 0; i < metrics.length; i++) {
            double pct = metrics[i][2];
            if (pct >= 80) {
                grades[i][0] = "A";
            } else if (pct >= 70) {
                grades[i][0] = "B";
            } else if (pct >= 60) {
                grades[i][0] = "C";
            } else if (pct >= 50) {
                grades[i][0] = "D";
            } else if (pct >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }
        return grades;
    }

    public static void displayScorecard(int[][] scores, double[][] metrics, String[][] grades) {
        System.out.printf("%-10s %-8s %-8s %-8s %-8s %-8s %-12s %-6s%n",
                "Student", "Physics", "Chem", "Math", "Total", "Average", "Percentage", "Grade");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf("%-10s %-8d %-8d %-8d %-8.0f %-8.2f %-12.2f %-6s%n",
                    "Student " + (i + 1),
                    scores[i][0],
                    scores[i][1],
                    scores[i][2],
                    metrics[i][0],
                    metrics[i][1],
                    metrics[i][2],
                    grades[i][0]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numStudents = scanner.nextInt();

        int[][] scores = generateScores(numStudents);
        double[][] metrics = calculateMetrics(scores);
        String[][] grades = calculateGrades(metrics);

        displayScorecard(scores, metrics, grades);
    }
}
