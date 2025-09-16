package controlflow;

public class Rollercoaster {
    public static void main(String[] args) {
        int weight = 35;
        int height = 160;

        if (weight > 40 && height > 120) {
            System.out.println("Congrats! You can ride!");
        } else {
            System.out.println("Sorry, You can't ride today.");
        }
    }
}
