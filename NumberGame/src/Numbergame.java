package Codsoft.NumberGame.src;

import java.util.Random;
import java.util.Scanner;

public class Numbergame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        char playAgain;

        do {

            int randomNumber = random.nextInt(100) + 1;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\n===== NUMBER GAME =====");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("Attempt " + attempt + ": ");
                int guess = sc.nextInt();

                if (guess == randomNumber) {

                    System.out.println("Correct Guess!");

                    score++;

                    guessedCorrectly = true;

                    break;
                }

                else if (guess > randomNumber) {
                    System.out.println("Too High!");
                }

                else {
                    System.out.println("Too Low!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println(
                    "You Lost! Number was: "
                    + randomNumber
                );
            }

            System.out.println("Current Score: " + score);

            System.out.print(
                "\nPlay Again? (Y/N): "
            );

            playAgain =
                sc.next().toUpperCase().charAt(0);

        } while (playAgain == 'Y');

        System.out.println(
            "\nFinal Score: " + score
        );

        System.out.println(
            "Thanks for Playing!"
        );

        sc.close();
    }
}
