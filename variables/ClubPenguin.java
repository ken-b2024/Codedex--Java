package variables;

import java.util.Scanner;

public class ClubPenguin {
    public static void main(String[] args) {
        double coinValue = 0.0045;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of coins you have: ");
        int answer = scanner.nextInt();

        System.out.println("Calculating...");
        double totalValue = answer * coinValue;
        System.out.println("The value of your coins in USD is:");
        System.out.println(totalValue);

        scanner.close();
    }
    
}