package com.aurora.suite.model.auth;

public class User {

    // Simple hard-coded authentication check
    public boolean authenticate(String username, String password) {
        String validUsername = "admin";      // default username
        String validPassword = "admin123";   // default password
        return validUsername.equals(username) && validPassword.equals(password);
    }
}
