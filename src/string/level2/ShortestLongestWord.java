package string.level2;

import java.util.Scanner;

public class ShortestLongestWord {
    public static int getLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            return count;
        }
    }

    public static String[] splitWords(String text) {
        int length = getLength(text);
        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ') {
                if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        StringBuilder currentWord = new StringBuilder();

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                currentWord.append(ch);
            } else {
                if (currentWord.length() > 0) {
                    words[wordIndex++] = currentWord.toString();
                    currentWord.setLength(0);
                }
            }
        }
        if (currentWord.length() > 0) {
            words[wordIndex] = currentWord.toString();
        }

        return words;
    }

    public static String[][] getWordsWithLengths(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(getLength(words[i]));
        }
        return result;
    }

    public static int[] findShortestAndLongestIndices(String[][] wordsData) {
        if (wordsData.length == 0) {
            return new int[]{-1, -1};
        }
        int shortestIdx = 0;
        int longestIdx = 0;
        int minLen = Integer.parseInt(wordsData[0][1]);
        int maxLen = Integer.parseInt(wordsData[0][1]);

        for (int i = 1; i < wordsData.length; i++) {
            int currentLen = Integer.parseInt(wordsData[i][1]);
            if (currentLen < minLen) {
                minLen = currentLen;
                shortestIdx = i;
            }
            if (currentLen > maxLen) {
                maxLen = currentLen;
                longestIdx = i;
            }
        }
        return new int[]{shortestIdx, longestIdx};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine().trim();

        String[] words = splitWords(text);
        String[][] wordsData = getWordsWithLengths(words);
        int[] indices = findShortestAndLongestIndices(wordsData);

        if (indices[0] != -1) {
            System.out.println("Shortest word: " + wordsData[indices[0]][0] + " (Length: " + wordsData[indices[0]][1] + ")");
            System.out.println("Longest word: " + wordsData[indices[1]][0] + " (Length: " + wordsData[indices[1]][1] + ")");
        }
    }
}
