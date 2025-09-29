package utilityclasses;

import java.util.Scanner;
import java.util.Random;

public class coinexchange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("What is your USD balance?: ");
        double dollar = scanner.nextDouble();
        double randomInflation = -0.03 + (0.05 - (-0.03)) * rand.nextDouble();

        double zelda = dollar * 0.44;
        double finalFantasy = dollar * 54.87;
        double superMario = dollar * 2.23;

        double adujustedRupees = zelda * randomInflation;
        double adujustedGil = finalFantasy * randomInflation;
        double adujustedCoins = superMario * randomInflation;

        System.out.println("Your rates today are:");
        System.out.println("_____________________");
        System.out.println("Rupees: " + adujustedRupees);
        System.out.println("Gil: " + adujustedGil);
        System.out.println("Golden Coins: " + adujustedCoins);

    }
}
