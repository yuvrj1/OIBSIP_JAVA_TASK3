import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    // --- You can tweak these three constants ---
    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalScore = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        boolean keepPlaying = true;

        while (keepPlaying) {
            int secret = new Random().nextInt(MAX - MIN + 1) + MIN; // secret in [MIN, MAX]
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\nI've picked a number between " + MIN + " and " + MAX + ".");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts. Good luck!");

            // --- One round ---
            while (attempts < MAX_ATTEMPTS) {
                int guess = readInt(sc, "Attempt " + (attempts + 1) + "/" + MAX_ATTEMPTS + " - Enter your guess: ");

                // Validate range (doesn't consume an attempt if out of range)
                if (guess < MIN || guess > MAX) {
                    System.out.println("Please enter a number between " + MIN + " and " + MAX + ".");
                    continue;
                }

                attempts++;

                if (guess == secret) {
                    System.out.println("🎉 Correct! You got it in " + attempts + (attempts == 1 ? " try." : " tries."));
                    // Simple scoring: more remaining attempts → higher score
                    int roundScore = 10 * (MAX_ATTEMPTS - attempts + 1);
                    totalScore += roundScore;
                    System.out.println("Round score: " + roundScore + " | Total score: " + totalScore);
                    guessed = true;
                    break;
                } else if (guess < secret) {
                    System.out.println("Too low.");
                } else {
                    System.out.println("Too high.");
                }
            }

            if (!guessed) {
                System.out.println("Out of attempts! The number was " + secret + ".");
            }

            keepPlaying = askYesNo(sc, "Play again? (y/n): ");
        }

        System.out.println("\nThanks for playing! Final score: " + totalScore);
        sc.close();
    }

    // Safely read an integer (keeps asking until user types a valid whole number)
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("That isn't a whole number. Try again.");
            }
        }
    }

    // Ask a yes/no question (accepts: y/yes/n/no)
    private static boolean askYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }
}
