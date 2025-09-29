package methods;

public class tvchannels {
    public static int multiply(int[] channelCodes) {
        int result = 1;
        for (int i = 0; i < channelCodes.length; i++) {
            result *= channelCodes[i];
        }
        return result;
    }

    public static int multiply(int a, int b, int c) {
        int product = a * b * c;
        return product;
    }

    public static double multiply(double e, double f) {
        double product = e * f;
        return product;
    }

}
