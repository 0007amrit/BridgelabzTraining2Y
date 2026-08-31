package array.level2;

import java.util.Scanner;

public class LargestDigitsDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        long temp = Math.abs(number);
        while (temp > 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] newArray = new int[maxDigit];
                for (int i = 0; i < index; i++) {
                    newArray[i] = digits[i];
                }
                digits = newArray;
            }
            digits[index] = (int) (temp % 10);
            temp /= 10;
            index++;
        }

        int largest = 0;
        int secondLargest = 0;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

    }
}