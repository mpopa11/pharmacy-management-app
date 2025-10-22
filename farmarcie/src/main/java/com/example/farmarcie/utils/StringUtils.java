/** Clasa cu utilitare pentru string-uri
 * @author Popa Mihai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.utils;

public class StringUtils {


    public static String trimIfNotNull(String value) {
        return value != null ? value.trim() : null;
    }


    public static boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }


    public static boolean isPositiveInteger(String value) {
        try {
            return Integer.parseInt(value) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isPositiveDouble(String value) {
        try {
            return Double.parseDouble(value) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}