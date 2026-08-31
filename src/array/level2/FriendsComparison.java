package array.level2;

import java.util.Scanner;

public class FriendsComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[3];
        double[] height = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter details for " + names[i] + ":");
            System.out.print("Age: ");
            age[i] = input.nextInt();
            System.out.print("Height: ");
            height[i] = input.nextDouble();
        }

        int minAgeIndex = 0;
        int maxHeightIndex = 0;

        for (int i = 1; i < 3; i++) {
            if (age[i] < age[minAgeIndex]) {
                minAgeIndex = i;
            }
            if (height[i] > height[maxHeightIndex]) {
                maxHeightIndex = i;
            }
        }

        System.out.println("\nYoungest friend: " + names[minAgeIndex] + " (Age: " + age[minAgeIndex] + ")");
        System.out.println("Tallest friend: " + names[maxHeightIndex] + " (Height: " + height[maxHeightIndex] + ")");

    }
}