package arrays;
import java.util.Arrays;

public class clue {
    public static void main(String[] args) {
        String[] password = {
            "ASDFDFA",
            "34958234985234820934",
            "243082304920394",
            "ASDFAFMMMMMMMMM99999999",
            "12212112",
            "23094230482"
        };
        Arrays.sort(password);

        String[] sortedPasswords = new String[3];
        for (int i = 0; i < 3; i++) {
            sortedPasswords[i] = password[i];
//            System.out.println(sortedPasswords[i]);
        }

        String passphrase = "";
        for (int i = 0; i < sortedPasswords.length; i++) {
            passphrase += sortedPasswords[i];
        }
        System.out.println(passphrase);
    }
}
