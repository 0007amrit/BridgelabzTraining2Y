package searching;

import java.util.Scanner;

public class FindWordInSentencesLinearSearch {
    public static String findSentenceWithWord(String[] sentences, String word) {
        for (int i = 0; i < sentences.length; i++) {
            if (sentences[i].contains(word)) {
                return sentences[i];
            }
        }
        return "Not Found";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of sentences: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        String[] sentences = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter sentence " + (i + 1) + ": ");
            sentences[i] = scanner.nextLine();
        }
        System.out.print("Enter word to search: ");
        String word = scanner.nextLine();

        String result = findSentenceWithWord(sentences, word);
        System.out.println("Result: " + result);
    }
}
