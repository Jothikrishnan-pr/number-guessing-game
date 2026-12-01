import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Number Guessing Game (console version)
 * Features: random number, higher/lower hints, attempt counter, max attempts,
 * play again, score tracking across rounds, and difficulty levels.
 */
public class NumberGuessingGame {

    // Difficulty settings: name, max number, max attempts
    private enum Difficulty {
        EASY("Easy", 50, 10),
        MEDIUM("Medium", 100, 7),
        HARD("Hard", 200, 5);

        final String label;
        final int max;
        final int attempts;

        Difficulty(String label, int max, int attempts) {
            this.label = label;
            this.max = max;
            this.attempts = attempts;
        }
    }

    // Stores the result of one finished round
    private static class RoundResult {
        final int round;
        final boolean won;
        final int attemptsUsed;
        final int secret;
        final Difficulty difficulty;

        RoundResult(int round, boolean won, int attemptsUsed, int secret, Difficulty difficulty) {
            this.round = round;
            this.won = won;
            this.attemptsUsed = attemptsUsed;
            this.secret = secret;
            this.difficulty = difficulty;
        }

        @Override
        public String toString() {
            if (won) {
                return "Round " + round + " [" + difficulty.label + "] - guessed in "
                        + attemptsUsed + (attemptsUsed == 1 ? " attempt" : " attempts");
            }
            return "Round " + round + " [" + difficulty.label + "] - lost (number was " + secret + ")";
        }
    }

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();
    private static final List<RoundResult> history = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=====================================");

        int round = 0;
        boolean playAgain;

        do {
            round++;
            Difficulty difficulty = chooseDifficulty();
            RoundResult result = playRound(round, difficulty);
            history.add(result);

            System.out.println("\n>> " + result);
            playAgain = askPlayAgain();
        } while (playAgain);

        printSummary();
        System.out.println("\nThanks for playing. Goodbye!");
        scanner.close();
    }

    /** Asks the player to pick a difficulty level. */
    private static Difficulty chooseDifficulty() {
        System.out.println("\nChoose difficulty:");
        System.out.println("  1. Easy   (1-50,  10 attempts)");
        System.out.println("  2. Medium (1-100,  7 attempts)");
        System.out.println("  3. Hard   (1-200,  5 attempts)");

        while (true) {
            System.out.print("Enter 1, 2 or 3: ");
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1": return Difficulty.EASY;
                case "2": return Difficulty.MEDIUM;
                case "3": return Difficulty.HARD;
                default:  System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
        }
    }

    /** Plays a single round and returns its result. */
    private static RoundResult playRound(int round, Difficulty d) {
        int secret = random.nextInt(d.max) + 1; // 1..max
        int attemptsUsed = 0;

        System.out.println("\n--- Round " + round + " (" + d.label + ") ---");
        System.out.println("I'm thinking of a number between 1 and " + d.max + ".");
        System.out.println("You have " + d.attempts + " attempts.");

        while (attemptsUsed < d.attempts) {
            System.out.println("\nAttempt " + (attemptsUsed + 1) + " of " + d.attempts
                    + " (" + (d.attempts - attemptsUsed) + " left)");
            int guess = readGuess(d.max);
            attemptsUsed++;

            if (guess == secret) {
                System.out.println("Correct!");
                return new RoundResult(round, true, attemptsUsed, secret, d);
            } else if (guess > secret) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }
        }

        System.out.println("\nYou Lost! The number was " + secret + ".");
        return new RoundResult(round, false, attemptsUsed, secret, d);
    }

    /** Reads a valid integer guess in range 1..max. Invalid input doesn't use an attempt. */
    private static int readGuess(int max) {
        while (true) {
            System.out.print("Enter your guess (1-" + max + "): ");
            String input = scanner.nextLine().trim();
            try {
                int guess = Integer.parseInt(input);
                if (guess < 1 || guess > max) {
                    System.out.println("Please enter a number between 1 and " + max + ".");
                    continue;
                }
                return guess;
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid number. Try again.");
            }
        }
    }

    /** Yes/no prompt for another round. */
    private static boolean askPlayAgain() {
        while (true) {
            System.out.print("\nPlay again? (yes/no): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("y")) return true;
            if (input.equals("no") || input.equals("n")) return false;
            System.out.println("Please type yes or no.");
        }
    }

    /** Prints the score summary of all rounds. */
    private static void printSummary() {
        System.out.println("\n=====================================");
        System.out.println("           FINAL SCORE SUMMARY");
        System.out.println("=====================================");

        int wins = 0;
        for (RoundResult r : history) {
            System.out.println(r);
            if (r.won) wins++;
        }
        System.out.println("-------------------------------------");
        System.out.println("Rounds played: " + history.size()
                + " | Won: " + wins + " | Lost: " + (history.size() - wins));
    }
}
