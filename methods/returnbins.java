package methods;

public class returnbins {
    public static void returnBin(String[] args) {
        int count = 0;
        for (int i = 0; i < args.length; i++) {
            count++;
            System.out.println(count + ". " + args[i] );
        }
    }
}
