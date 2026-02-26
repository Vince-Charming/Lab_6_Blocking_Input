import java.util.Scanner;
import java.util.Random; // Required for random number generation

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random generator = new Random();

        // Generate random int value between 1 to 10 inclusive
        int randomNumber = generator.nextInt(10) + 1;

        int guess = 0;
        String trash = "";
        boolean done = false;

        System.out.println("Welcome to the High or Low Guessing Game!");

        // Bulletproof input for the guess
        do {
            System.out.print("Guess a number between 1 and 10: ");

            if (in.hasNextInt()) { // Check if it's an integer
                guess = in.nextInt();
                in.nextLine(); // clear the buffer

                // Now check if it's within the valid range (1 to 10)
                if (guess >= 1 && guess <= 10) {
                    done = true; // valid integer and valid range, end the loop
                } else {
                    System.out.println("\nYou guessed: " + guess);
                    System.out.println("Your guess must be strictly between 1 and 10. Try again!");
                }
            } else {
                trash = in.nextLine(); // read the bad input as a String
                System.out.println("\nYou entered: " + trash);
                System.out.println("Please enter a valid whole number!");
            }
        } while (!done);

        // Display the random number and the result
        System.out.println("\nThe random number was: " + randomNumber);

        if (guess == randomNumber) {
            System.out.println("You are on the money!");
        } else if (guess > randomNumber) {
            System.out.println("Your guess was high!");
        } else {
            System.out.println("Your guess was low!");
        }
    }
}