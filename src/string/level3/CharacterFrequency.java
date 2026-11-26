package string.level3;

import java.util.Scanner;

public class CharacterFrequency {
    public static String[][] findFrequency(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i)]++;
        }

        int distinctCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (freq[ch] > 0) {
                distinctCount++;
                freq[ch] = -freq[ch];
            }
        }

        String[][] result = new String[distinctCount][2];
        int index = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (freq[ch] < 0) {
                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(-freq[ch]);
                freq[ch] = 0;
                index++;
            }
        }
        return result;
    }

    public static void displayFrequency(String[][] freqTable) {
        System.out.printf("%-10s %-10s%n", "Character", "Frequency");
        for (int i = 0; i < freqTable.length; i++) {
            System.out.printf("%-10s %-10s%n", freqTable[i][0], freqTable[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[][] freqTable = findFrequency(text);
        displayFrequency(freqTable);
    }
}
