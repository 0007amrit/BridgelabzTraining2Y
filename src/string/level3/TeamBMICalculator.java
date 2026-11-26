package string.level3;

import java.util.Scanner;

public class TeamBMICalculator {
    public static String getBMIStatus(double bmi) {
        if (bmi <= 18.4) {
            return "Underweight";
        } else if (bmi <= 24.9) {
            return "Normal";
        } else if (bmi <= 39.9) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static String[][] computeBMIData(double[][] personData) {
        String[][] result = new String[personData.length][4];
        for (int i = 0; i < personData.length; i++) {
            double weight = personData[i][0];
            double heightCm = personData[i][1];
            double heightM = heightCm / 100.0;
            double bmi = weight / (heightM * heightM);
            double roundedBMI = Math.round(bmi * 100.0) / 100.0;

            result[i][0] = String.valueOf(heightCm);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.valueOf(roundedBMI);
            result[i][3] = getBMIStatus(roundedBMI);
        }
        return result;
    }

    public static void displayBMITable(String[][] data) {
        System.out.printf("%-10s %-12s %-12s %-10s %-15s%n", "Person", "Height(cm)", "Weight(kg)", "BMI", "Status");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-10s %-12s %-12s %-10s %-15s%n",
                    "Person " + (i + 1), data[i][0], data[i][1], data[i][2], data[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numPersons = 10;
        double[][] personData = new double[numPersons][2];

        System.out.print("Enter 1 to input custom data or 2 to use default team data: ");
        int choice = scanner.hasNextInt() ? scanner.nextInt() : 2;

        if (choice == 1) {
            for (int i = 0; i < numPersons; i++) {
                System.out.print("Enter weight (kg) and height (cm) for person " + (i + 1) + ": ");
                personData[i][0] = scanner.nextDouble();
                personData[i][1] = scanner.nextDouble();
            }
        } else {
            double[][] defaults = {
                {60, 165}, {75, 172}, {50, 158}, {85, 178}, {92, 180},
                {48, 155}, {70, 168}, {65, 170}, {110, 160}, {78, 175}
            };
            personData = defaults;
        }

        String[][] bmiReport = computeBMIData(personData);
        displayBMITable(bmiReport);
    }
}
