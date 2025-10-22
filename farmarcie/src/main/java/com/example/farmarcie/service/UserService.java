/**
 * Clasa pentru Service-ul User
 * @author Popa Mihai
 * @version 10 Decembrie 2024
 */

package com.example.farmarcie.service;

import com.example.farmarcie.model.User;
import com.example.farmarcie.repository.UserRepository;
import com.example.farmarcie.utils.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User authenticateUser(String username, String password) {
        // Validate input
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username-ul nu poate fi gol.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Parola nu poate fi goala.");
        }

        // Fetch user and validate credentials
        Optional<User> userOptional = userRepository.findByUsername(username.trim());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Username sau parola incorecte.");
        }

        User user = userOptional.get();
        if (!user.isActiv()) {
            throw new IllegalArgumentException("Utilizatorul nu exista.");
        }

        if (!PasswordUtil.validatePassword(password.trim(), user.getPassword())) {
            throw new IllegalArgumentException("Username sau parola incorecte.");
        }

        return user;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}