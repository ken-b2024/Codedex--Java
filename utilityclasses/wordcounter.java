package utilityclasses;
import java.util.Scanner;

public class wordcounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter a sentence: ");
        String sentence = scanner.nextLine();

        String[] words = sentence.trim().split("\\s+");
        int wordCount = words.length;

        System.out.println("This sentence has "+wordCount+" words!");
    }
}
