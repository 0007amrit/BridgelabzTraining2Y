package searching;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ByteStreamToCharacterStream {
    public static void readByteStreamAsChars(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {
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
            filePath = "sample_byte_demo.txt";
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                byte[] bytes = "Converting byte stream to character stream using InputStreamReader.\nUTF-8 encoding preserved.".getBytes(StandardCharsets.UTF_8);
                fos.write(bytes);
            } catch (IOException e) {
                System.out.println("Error creating sample file: " + e.getMessage());
            }
        }

        readByteStreamAsChars(filePath);

        if (filePath.equals("sample_byte_demo.txt")) {
            new File(filePath).delete();
        }
    }
}
