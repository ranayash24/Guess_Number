package com.example.demo.game;

import com.example.demo.io.ConsoleIO;
import com.example.demo.score.HighScoreStore;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class GuessingGameService {

    private final ConsoleIO io;
    private final HighScoreStore highScoreStore;

    public GuessingGameService(ConsoleIO io, HighScoreStore highScoreStore) {
        this.io = io;
        this.highScoreStore = highScoreStore;
    }

    public void start() {
        io.println("Welcome to the Number Guessing Game!");
        io.println("I'm thinking of a number between 1 and 100.");
        io.println("");

        boolean playAgain = true;

        while (playAgain) {
            Difficulty difficulty = chooseDifficulty();
            playOneRound(difficulty);

            io.println("");
            playAgain = io.readYesNo("Do you want to play again? (y/n): ");
            io.println("");
        }

        io.println("Thanks for playing! Bye 👋");
    }

    private Difficulty chooseDifficulty() {
        io.println("Please select the difficulty level:");
        io.println("1. Easy (10 chances)");
        io.println("2. Medium (5 chances)");
        io.println("3. Hard (3 chances)");

        Difficulty chosen = null;
        while (chosen == null) {
            int choice = io.readInt("Enter your choice: ");
            chosen = Difficulty.fromChoice(choice);
            if (chosen == null) io.println("Invalid choice. Please enter 1, 2, or 3.\n");
        }

        io.println("Great! You have selected the " + chosen.getLabel() + " difficulty level.");

        Integer best = highScoreStore.getBestAttempts(chosen);
        if (best != null) {
            io.println("🏆 High Score (" + chosen.getLabel() + "): " + best + " attempts");
        }

        io.println("You have " + chosen.getChances() + " chances to guess the correct number.");
        io.println("Let's start the game!\n");

        return chosen;
    }

    private void playOneRound(Difficulty difficulty) {
        int secret = ThreadLocalRandom.current().nextInt(1, 101);
        int chances = difficulty.getChances();

        int attemptsUsed = 0;
        boolean won = false;

        long start = System.nanoTime();

        while (attemptsUsed < chances) {
            int guess = io.readIntInRange("Enter your guess (1-100): ", 1, 100);
            attemptsUsed++;

            if (guess == secret) {
                won = true;
                break;
            } else if (guess > secret) {
                io.println("Incorrect! The number is less than " + guess + ".");
            } else {
                io.println("Incorrect! The number is greater than " + guess + ".");
            }

            io.println("Chances left: " + (chances - attemptsUsed));
            io.println("");
        }

        long end = System.nanoTime();
        double seconds = (end - start) / 1_000_000_000.0;

        if (won) {
            io.println("🎉 Congratulations! You guessed the correct number in " + attemptsUsed + " attempts.");
            io.println("⏱ Time taken: " + String.format("%.2f", seconds) + " seconds.");

            boolean newBest = highScoreStore.updateIfBetter(difficulty, attemptsUsed);
            if (newBest) {
                io.println("🔥 New High Score for " + difficulty.getLabel() + "!");
            }
        } else {
            io.println("❌ Game over! You're out of chances.");
            io.println("The correct number was: " + secret);
            io.println("⏱ Time taken: " + String.format("%.2f", seconds) + " seconds.");
        }
    }
}
