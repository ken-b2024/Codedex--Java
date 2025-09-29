package utilityclasses;

public class math {
    public static int launchCalculator(double timeOne, double timeTwo) {
        int distanceTraveled = (int) Math.round(timeOne * timeTwo);
        System.out.println("Rounded distance: "+distanceTraveled+" meters");

        return distanceTraveled;
    }
    public static void main(String[] args) {
        launchCalculator(65520.95, 732.73);
    }
}
