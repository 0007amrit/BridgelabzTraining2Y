package array.level1;

import java.util.Scanner;

public class StoreUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == 10) {
                break;
            }
            double val = input.nextDouble();
            if (val <= 0) {
                break;
            }
            numbers[index] = val;
            index++;
        }

        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i] + " ");
            total += numbers[i];
        }

        System.out.println("\nTotal sum: " + total);
    }
}
