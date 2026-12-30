
import java.util.Scanner;
import java.util.Locale;

public class Hill {

    // Q1 : Calcul du modulo 26
    private static int mod26(int x) {
        return ((x % 26) + 26) % 26;
    }

    // Q2 : Calcul du PGCD
    private static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    // Lecture securisee d'un entier
    private static int readInt(Scanner keyboard, String label) {
        while (true) {
            System.out.print(label);

            if (keyboard.hasNextInt()) {
                return keyboard.nextInt();
            }

            keyboard.next();
            System.out.println("Entrez un entier valide !");
        }
    }

    // Q3 : Saisie de la matrice cle
    private static int[][] getKeyMatrix(Scanner keyboard) {

        int[][] keyMatrix = new int[2][2];

        System.out.println("Entrez les elements de la matrice :");

        keyMatrix[0][0] = mod26(readInt(keyboard, "a = "));
        keyMatrix[0][1] = mod26(readInt(keyboard, "b = "));
        keyMatrix[1][0] = mod26(readInt(keyboard, "c = "));
        keyMatrix[1][1] = mod26(readInt(keyboard, "d = "));
        return keyMatrix;
    }

    // Q4 : Verification de l'inversibilite
    private static void isValidMatrix(int[][] keyMatrix) {

        int det = keyMatrix[0][0] * keyMatrix[1][1]
                - keyMatrix[0][1] * keyMatrix[1][0];

        if (gcd(det, 26) != 1) {
            throw new IllegalArgumentException(
                "Matrice non inversible modulo 26 !"
            );
        }

        System.out.println("Matrice valide.");
    }

    // Q5 : Calcul de la matrice inverse
    private static int[][] reverseMatrix(int[][] keyMatrix) {

        int a = keyMatrix[0][0];
        int b = keyMatrix[0][1];
        int c = keyMatrix[1][0];
        int d = keyMatrix[1][1];

        int det = mod26(a * d - b * c);
        int detInverse = -1;

        for (int i = 1; i < 26; i++) {
            if (mod26(det * i) == 1) {
                detInverse = i;
                break;
            }
        }

        if (detInverse == -1) {
            throw new IllegalArgumentException(
                "Inverse du determinant introuvable !"
            );
        }

        int[][] inverse = new int[2][2];

        inverse[0][0] = mod26(detInverse * d);
        inverse[0][1] = mod26(detInverse * (-b));
        inverse[1][0] = mod26(detInverse * (-c));
        inverse[1][1] = mod26(detInverse * a);

        return inverse;
    }

    // Q6 : Chiffrement
    private static void encrypt(String phrase, Scanner keyboard) {

        int[][] keyMatrix = getKeyMatrix(keyboard);
        isValidMatrix(keyMatrix);

        phrase = phrase.toUpperCase(Locale.ROOT)
                       .replaceAll("[^A-Z]", "");

        // Padding si la longueur est impaire
        if (phrase.length() % 2 != 0) {
            phrase += "X";
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < phrase.length(); i += 2) {

            int x = phrase.charAt(i) - 'A';
            int y = phrase.charAt(i + 1) - 'A';

            int c1 = mod26(keyMatrix[0][0] * x
                         + keyMatrix[0][1] * y);

            int c2 = mod26(keyMatrix[1][0] * x
                         + keyMatrix[1][1] * y);

            result.append((char) ('A' + c1));
            result.append((char) ('A' + c2));
        }

        System.out.println("Message prepare : " + phrase);
        System.out.println("Message chiffre : " + result);
    }

    // Q7 : Dechiffrement
    private static void decrypt(String phrase, Scanner keyboard) {

        int[][] keyMatrix = getKeyMatrix(keyboard);
        isValidMatrix(keyMatrix);

        int[][] inverse = reverseMatrix(keyMatrix);

        phrase = phrase.toUpperCase(Locale.ROOT)
                       .replaceAll("[^A-Z]", "");

        if (phrase.length() % 2 != 0) {
            throw new IllegalArgumentException(
                "Le message chiffre doit avoir une longueur paire !"
            );
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < phrase.length(); i += 2) {

            int x = phrase.charAt(i) - 'A';
            int y = phrase.charAt(i + 1) - 'A';

            int m1 = mod26(inverse[0][0] * x
                         + inverse[0][1] * y);

            int m2 = mod26(inverse[1][0] * x
                         + inverse[1][1] * y);

            result.append((char) ('A' + m1));
            result.append((char) ('A' + m2));
        }

        System.out.println("Matrice inverse :");
        System.out.println(inverse[0][0] + " " + inverse[0][1]);
        System.out.println(inverse[1][0] + " " + inverse[1][1]);

        System.out.println("Message dechiffre : " + result);
    }

    // Programme principal
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.println("=== CHIFFREMENT DE HILL ===");
        System.out.println("1. Chiffrer un message");
        System.out.println("2. Dechiffrer un message");

        int choix = readInt(keyboard, "Votre choix : ");
        keyboard.nextLine();

        if (choix != 1 && choix != 2) {
            System.out.println("Choix invalide !");
            keyboard.close();
            return;
        }

        System.out.print("Entrez le message : ");
        String phrase = keyboard.nextLine();

        try {
            if (choix == 1) {
                encrypt(phrase, keyboard);
            } else {
                decrypt(phrase, keyboard);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        keyboard.close();
    }
}
