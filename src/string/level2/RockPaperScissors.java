package string.level2;

import java.util.Scanner;

public class RockPaperScissors {
    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        if (choice == 0) {
            return "rock";
        } else if (choice == 1) {
            return "paper";
        } else {
            return "scissors";
        }
    }

    public static String getWinner(String user, String computer) {
        user = user.toLowerCase();
        computer = computer.toLowerCase();
        if (user.equals(computer)) {
            return "Draw";
        }
        if ((user.equals("rock") && computer.equals("scissors")) ||
            (user.equals("paper") && computer.equals("rock")) ||
            (user.equals("scissors") && computer.equals("paper"))) {
            return "User";
        }
        return "Computer";
    }

    public static String[][] calculateStats(int userWins, int computerWins, int draws, int totalGames) {
        String[][] stats = new String[3][3];
        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f%%", (userWins * 100.0) / totalGames);

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(computerWins);
        stats[1][2] = String.format("%.2f%%", (computerWins * 100.0) / totalGames);

        stats[2][0] = "Draws";
        stats[2][1] = String.valueOf(draws);
        stats[2][2] = String.format("%.2f%%", (draws * 100.0) / totalGames);

        return stats;
    }

    public static void displayResults(String[][] results, String[][] stats) {
        System.out.printf("%-6s %-12s %-12s %-10s%n", "Game", "User", "Computer", "Winner");
        for (int i = 0; i < results.length; i++) {
            System.out.printf("%-6s %-12s %-12s %-10s%n", results[i][0], results[i][1], results[i][2], results[i][3]);
        }
        System.out.println();
        System.out.printf("%-12s %-8s %-12s%n", "Player", "Wins", "Percentage");
        for (int i = 0; i < stats.length; i++) {
            System.out.printf("%-12s %-8s %-12s%n", stats[i][0], stats[i][1], stats[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int totalGames = scanner.nextInt();

        String[][] gameRecords = new String[totalGames][4];
        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < totalGames; i++) {
            System.out.print("Game " + (i + 1) + " - Enter choice (rock/paper/scissors): ");
            String userChoice = scanner.next();
            String compChoice = getComputerChoice();
            String winner = getWinner(userChoice, compChoice);

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }

            gameRecords[i][0] = String.valueOf(i + 1);
            gameRecords[i][1] = userChoice;
            gameRecords[i][2] = compChoice;
            gameRecords[i][3] = winner;
        }

        String[][] stats = calculateStats(userWins, computerWins, draws, totalGames);
        displayResults(gameRecords, stats);
    }
}
