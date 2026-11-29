package recursion;

import java.util.Scanner;

public class Permutations {
    public static void permute(String chosen, String remaining) {
        if (remaining.isEmpty()) {
            System.out.println(chosen);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            char ch = remaining.charAt(i);
            String newChosen = chosen + ch;
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            permute(newChosen, newRemaining);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        System.out.println("All permutations of \"" + input + "\":");
        permute("", input);
    }
}
