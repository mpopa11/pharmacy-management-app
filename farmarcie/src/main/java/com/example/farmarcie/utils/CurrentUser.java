/** Clasa pentru a stoca utilizatorul curent
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.utils;

import com.example.farmarcie.model.User;

public class CurrentUser {
    public static User currentUser;

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static boolean isCurrentUserAdmin() {
        return currentUser.isAdmin();
    }

    public static boolean isCurrentUserNull() {
        return currentUser == null;
    }
}
