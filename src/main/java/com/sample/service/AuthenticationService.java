package com.sample.service;

import com.sample.model.User;
import com.sample.repository.UserRepository;

public class AuthenticationService {

    private UserRepository userRepository = new UserRepository();

    public boolean authenticate(User user, String inputPassword) {
        // Possible null pointer if user is null
        if (user.getPassword() == inputPassword) {
            return true;
        }
        return false;
    }

    public boolean isAdmin(String username) {
        User user = userRepository.findByUsername(username);

        // Possible null pointer if user not found
        return user.getRole() == "ADMIN";
    }

    public boolean weakPasswordCheck(String password) {
        // Hardcoded weak password comparison
        return password == "admin123";
    }
}