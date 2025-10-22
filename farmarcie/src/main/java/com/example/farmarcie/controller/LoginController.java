/**
 * Clasa pentru Controller-ul de Login
 * @author Popa Mihai
 * @version 27 Decembrie 2024
 */

package com.example.farmarcie.controller;

import com.example.farmarcie.model.User;
import com.example.farmarcie.utils.CurrentUser;
import org.springframework.ui.Model;
import com.example.farmarcie.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String defaultRedirect() {
        return "login";  // Shows the login page
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";  // Shows the login form
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {
        try {
            User authenticatedUser = userService.authenticateUser(username, password);
            CurrentUser.setCurrentUser(authenticatedUser);

            if (authenticatedUser.isAdmin()) {
                return "redirect:/admin_home";  // Redirects to admin home if user is admin
            } else {
                return "redirect:/non_admin_home";  // Redirects to non-admin home if user is not admin
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "login";  // Returns to login page with error message
        }
    }

    @GetMapping("/admin_home")
    public String showAdminHomePage() {
        return (CurrentUser.isCurrentUserNull()) ? "login" : (CurrentUser.isCurrentUserAdmin()
                ? "admin_home" : "non_admin_home");
    }

    @GetMapping("/non_admin_home")
    public String showNonAdminHomePage() {
        return (CurrentUser.isCurrentUserNull()) ? "login" : (CurrentUser.isCurrentUserAdmin()
                ? "admin_home" : "non_admin_home");
    }
}