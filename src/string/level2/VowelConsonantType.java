package string.level2;

import java.util.Scanner;

public class VowelConsonantType {
    public static String checkChar(char ch) {
        char lower = ch;
        if (lower >= 'A' && lower <= 'Z') {
            lower = (char) (lower + 32);
        }
        if (lower >= 'a' && lower <= 'z') {
            if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                return "Vowel";
            }
            return "Consonant";
        }
        return "Not a Letter";
    }

    public static String[][] classifyCharacters(String text) {
        String[][] result = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            result[i][0] = String.valueOf(ch);
            result[i][1] = checkChar(ch);
        }
        return result;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-10s %-15s%n", "Character", "Type");
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%-10s %-15s%n", table[i][0], table[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String[][] table = classifyCharacters(text);
        displayTable(table);
    }
}
