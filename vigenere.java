
import java.util.Scanner;
import java.util.Locale;

public class vigenere {

    // Question 2 : Chiffrement
    public static String encrypt(String line, final String key) {

        StringBuilder result = new StringBuilder();

        line = line.toUpperCase(Locale.ROOT);
        int j = 0;

        for (int i = 0; i < line.length(); i++) {

            char c = line.charAt(i);

            if (c >= 'A' && c <= 'Z') {

                int m = c - 'A';
                int k = key.charAt(j % key.length()) - 'A';

                char encrypted = (char) ('A' + (m + k) % 26);

                result.append(encrypted);
                j++;
            }
        }

        return result.toString();
    }

    // Question 3 : Dechiffrement
    public static String decrypt(String text, final String key) {

        StringBuilder result = new StringBuilder();

        text = text.toUpperCase(Locale.ROOT);
        int j = 0;

        for (int i = 0; i < text.length(); i++) {

            char c = text.charAt(i);

            if (c >= 'A' && c <= 'Z') {

                int m = c - 'A';
                int k = key.charAt(j % key.length()) - 'A';

                char decrypted = (char) ('A' + (m - k + 26) % 26);

                result.append(decrypted);
                j++;
            }
        }

        return result.toString();
    }

    // Question 4 : Programme principal
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String key;

        do {
            System.out.println("Saisissez la cle (key) : ");
            key = scanner.nextLine().toUpperCase(Locale.ROOT);

            if (!key.matches("[A-Z]+")) {
                System.out.println("Cle invalide !");
            }

        } while (!key.matches("[A-Z]+"));

        System.out.println("Saisissez votre texte a chiffrer : ");
        String message = scanner.nextLine();

        String encrypted = encrypt(message, key);
        String decrypted = decrypt(encrypted, key);

        System.out.println("Message : " + message);
        System.out.println("Encrypted message : " + encrypted);
        System.out.println("Decrypted message : " + decrypted);

        scanner.close();
    }
}
