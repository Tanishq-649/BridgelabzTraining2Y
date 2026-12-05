package strings_level_2;

import java.util.Scanner;

public class RockPaperScissors {

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        }

        return "Scissors";
    }

    public static String findWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "Tie";
        }

        if (user.equals("Rock") && computer.equals("Scissors")
                || user.equals("Paper") && computer.equals("Rock")
                || user.equals("Scissors") && computer.equals("Paper")) {
            return "User";
        }

        return "Computer";
    }

    public static String[][] calculateStatistics(int userWins, int computerWins, int ties, int games) {
        String[][] result = new String[2][3];

        double userPercentage = (double) userWins / games * 100;
        double computerPercentage = (double) computerWins / games * 100;

        result[0][0] = String.valueOf(userWins);
        result[0][1] = String.valueOf(Math.round(userPercentage * 100.0) / 100.0);
        result[0][2] = "User";

        result[1][0] = String.valueOf(computerWins);
        result[1][1] = String.valueOf(Math.round(computerPercentage * 100.0) / 100.0);
        result[1][2] = "Computer";

        return result;
    }

    public static void displayResults(String[][] games, String[][] statistics, int ties) {
        System.out.println("\nGame Results");
        System.out.println("Game\tUser\t\tComputer\tWinner");

        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" + games[i][0] + "\t\t"
                    + games[i][1] + "\t\t" + games[i][2]);
        }

        System.out.println("\nWinning Statistics");
        System.out.println("Player\t\tWins\tWinning Percentage");

        for (int i = 0; i < statistics.length; i++) {
            System.out.println(statistics[i][2] + "\t\t"
                    + statistics[i][0] + "\t"
                    + statistics[i][1] + "%");
        }

        System.out.println("Ties: " + ties);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int numberOfGames = input.nextInt();

        if (numberOfGames <= 0) {
            System.out.println("Invalid number of games.");
            input.close();
            return;
        }

        String[][] games = new String[numberOfGames][3];

        int userWins = 0;
        int computerWins = 0;
        int ties = 0;

        for (int i = 0; i < numberOfGames; i++) {
            System.out.println("\nGame " + (i + 1));
            System.out.print("Enter Rock, Paper, or Scissors: ");

            String userChoice = input.next();

            if (!userChoice.equalsIgnoreCase("Rock")
                    && !userChoice.equalsIgnoreCase("Paper")
                    && !userChoice.equalsIgnoreCase("Scissors")) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            userChoice = userChoice.substring(0, 1).toUpperCase()
                    + userChoice.substring(1).toLowerCase();

            String computerChoice = getComputerChoice();
            String winner = findWinner(userChoice, computerChoice);

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                ties++;
            }

            games[i][0] = userChoice;
            games[i][1] = computerChoice;
            games[i][2] = winner;
        }

        String[][] statistics = calculateStatistics(
                userWins, computerWins, ties, numberOfGames);

        displayResults(games, statistics, ties);

        input.close();
    }
}
