package searching;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CountWordOccurrencesFileReader {
    public static int countWordInFile(String filePath, String targetWord) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (int i = 0; i < words.length; i++) {
                    if (words[i].equalsIgnoreCase(targetWord)) {
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter file path (or press enter for demo): ");
        String filePath = scanner.nextLine().trim();
        System.out.print("Enter word to count: ");
        String targetWord = scanner.nextLine().trim();

        if (filePath.isEmpty()) {
            filePath = "sample_word_demo.txt";
            try (FileWriter fw = new FileWriter(filePath)) {
                fw.write("Java is a high-level language. Learning Java with Java exercises.");
            } catch (IOException e) {
                System.out.println("Error creating sample file: " + e.getMessage());
            }
            if (targetWord.isEmpty()) {
                targetWord = "Java";
            }
        }

        int count = countWordInFile(filePath, targetWord);
        System.out.println("Occurrence of '" + targetWord + "': " + count);

        if (filePath.equals("sample_word_demo.txt")) {
            new File(filePath).delete();
        }
    }
}
