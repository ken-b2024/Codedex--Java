package utilityclasses;
import java.util.Scanner;
import java.util.Random;

public class random {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Pick a number between 1 and 10: ");
        int number = scanner.nextInt();

        int guess = rand.nextInt(11);
        System.out.println("The computer guesses "+guess);

        if (number == guess) {
            System.out.println("The computer guessed right!");
        }else {
            while (number != guess) {
                System.out.println("The computer guessed wrong! Try again.");
                System.out.print("Pick a number between 1 and 10: ");
                int newNumber = scanner.nextInt();
                int newGuess = rand.nextInt(11);
                System.out.println("The computer guesses "+newGuess);
                if (newNumber == newGuess) {
                System.out.println("The computer guessed right!");
                break;
                }
            }
        }
    }
}
