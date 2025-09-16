package loops;

public class hitthebreaks {
    public static void main(String[] args) {
        int NUM = 1;
        while (NUM < 10) {
            if (NUM % 2 == 0 && NUM % 3 == 0) {
                System.out.println("Break at " + NUM);
                break;
            }
            NUM++;
        }
    }
    
}