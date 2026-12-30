
import java.util.Scanner;

public class CesarEncryption {

    // Question 2 : Saisie du message
    public static String inputFromUser(Scanner scanner) {
        System.out.print("Entrez le message : ");
        return scanner.nextLine();
    }

    // Question 3 : Saisie de la cle
    public static int getShiftFromUser(Scanner scanner) {
        while (true) {
            System.out.print("Entrez la cle (n > 0) : ");

            if (scanner.hasNextInt()) {
                int shift = scanner.nextInt();
                scanner.nextLine();

                if (shift > 0) {
                    return shift;
                }
            } else {
                scanner.nextLine();
            }

            System.out.println("Cle invalide !");
        }
    }

    // Question 4 : Chiffrement
    public static String encrypt(String message, int shift) {
        StringBuilder result = new StringBuilder();
        shift = Math.floorMod(shift, 26);

        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + shift) % 26);
            } else if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + shift) % 26);
            }

            result.append(c);
        }

        return result.toString();
    }

    // Question 5 : Dechiffrement
    public static String decrypt(String message, int shift) {
        return encrypt(message, -shift);
    }

    // Question 1 : Programme principal
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String message = inputFromUser(scanner);
        int shift = getShiftFromUser(scanner);

        String encrypted = encrypt(message, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("Message initial : " + message);
        System.out.println("Message chiffre : " + encrypted);
        System.out.println("Message dechiffre : " + decrypted);

        scanner.close();
    }
}
