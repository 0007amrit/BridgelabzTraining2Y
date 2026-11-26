package string.level1;

import java.util.Scanner;

public class ToUpperCaseDemo {
    public static String convertToUpperCase(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                sb.append((char) (ch - 32));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String customUpper = convertToUpperCase(text);
        String builtInUpper = text.toUpperCase();

        System.out.println("Custom upper: " + customUpper);
        System.out.println("Built-in upper: " + builtInUpper);
        System.out.println("Are both same? " + compareStrings(customUpper, builtInUpper));
    }
}
