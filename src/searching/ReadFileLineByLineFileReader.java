package searching;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReadFileLineByLineFileReader {
    public static void readFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter file path (or press enter for demo): ");
        String filePath = scanner.nextLine().trim();

        if (filePath.isEmpty()) {
            filePath = "sample_read_demo.txt";
            try (FileWriter fw = new FileWriter(filePath)) {
                fw.write("Line 1: Welcome to Java I/O\nLine 2: Reading file line by line\nLine 3: End of file");
            } catch (IOException e) {
                System.out.println("Error creating sample file: " + e.getMessage());
            }
        }

        readFile(filePath);

        if (filePath.equals("sample_read_demo.txt")) {
            new File(filePath).delete();
        }
    }
}
