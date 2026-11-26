package string.level1;

import java.util.Scanner;

public class IllegalArgumentDemo {
    public static String generateException(String text, int start, int end) {
        if (start > end) {
            throw new IllegalArgumentException("Start index cannot be greater than end index");
        }
        return text.substring(start, end);
    }

    public static void handleException(String text, int start, int end) {
        try {
            generateException(text, start, end);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.next();
        handleException(text, 5, 2);
    }
}
