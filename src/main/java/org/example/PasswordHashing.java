package org.example;
import org.mindrot.jbcrypt.BCrypt;
public class PasswordHashing { public static String hashPassword(String plainPassword) {
    // Generate a salt and hash the password
    return BCrypt.hashpw(plainPassword, BCrypt.gensalt());
}

    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        // Check if the password matches the hash
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }

    public static void main(String[] args) {
        String password = "mySecureP@ssword";
        String hashed = hashPassword(password);
        System.out.println("Hashed Password: " + hashed);

        // Verify the password
        boolean isValid = verifyPassword("mySecureP@ssword", hashed);
        System.out.println("Password valid: " + isValid);  // true
    }
}
