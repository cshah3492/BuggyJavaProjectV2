package com.sample.repository;

import com.sample.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    private Map<String, User> users = new HashMap<String, User>();

    public UserRepository() {
        users.put("admin", new User("admin", "admin123", "ADMIN"));
        users.put("user", new User("user", "password", "USER"));
    }

    public User findByUsername(String username) {
        return users.get(username);
    }

    public String buildUserQuery(String username) {
        // SQL-injection-style unsafe query construction
        return "SELECT * FROM users WHERE username = '" + username + "'";
    }
}