import java.util.Scanner;

/**
 * Project: Caesar Cipher Implementation
 * Course: Networks and Communication Security (NENG 361)
 * Student: Bassam Alshammari
 */
public class CaesarCipher {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Caesar Cipher Implementation (NENG 361) ===");
        
        // 1. User Interface: Inputting the key
        System.out.print("Enter the secret key (1-25): ");
        int key = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // 2. User Interface: Inputting the message
        System.out.print("Enter the message to encrypt: ");
        String message = scanner.nextLine();

        // 3. Encryption Process
        String encryptedMessage = encrypt(message, key);
        System.out.println("\n[Encryption Module]");
        System.out.println("Ciphertext: " + encryptedMessage);

        // 4. Decryption Process
        String decryptedMessage = decrypt(encryptedMessage, key);
        System.out.println("\n[Decryption Module]");
        System.out.println("Decrypted Text: " + decryptedMessage);

        System.out.println("\nProcess completed successfully.");
        scanner.close();
    }

    /**
     * Encrypts the plaintext using the Caesar Cipher logic.
     * Formula: C = (P + k) mod 26
     */
    public static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            // Process only alphabetic characters
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                // Apply the shift and wrap around the alphabet
                ch = (char) ((ch - base + key) % 26 + base);
            }
            result.append(ch);
        }
        return result.toString();
    }

    /**
     * Decrypts the ciphertext by reversing the shift.
     * Formula: P = (C - k) mod 26
     */
    public static String decrypt(String text, int key) {
        // Decrypting is simply encrypting with the reverse shift
        return encrypt(text, 26 - (key % 26));
    }
}