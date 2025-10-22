/** Clasa pentru criptarea parolelor
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */


package com.example.farmarcie.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class PasswordUtil {

    public static String generateSHA256 (String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean validatePassword (String rawPassword, String hashedPassword) {
        return hashedPassword.equals(generateSHA256(rawPassword));
    }
}
