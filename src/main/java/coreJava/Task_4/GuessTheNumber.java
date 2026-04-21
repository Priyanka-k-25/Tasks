package coreJava.Task_4;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1; // 1–100
        int guess;
        int attempts = 0;
        int maxAttempts = 5;

        System.out.println("Guess a number between 1 and 100");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else {
                System.out.println("✅ Correct! You guessed it in " + attempts + " attempts.");
                break;
            }

        } while (attempts < maxAttempts);

        if (guess != numberToGuess) {
            System.out.println("❌ Out of tries! The number was: " + numberToGuess);
        }

        sc.close();
    }
}