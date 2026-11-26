package string.level1;

import java.util.Scanner;

public class NumberFormatDemo {
    public static int generateException(String text) {
        return Integer.parseInt(text);
    }

    public static void handleException(String text) {
        try {
            generateException(text);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text to parse: ");
        String text = scanner.next();
        handleException(text);
    }
}
