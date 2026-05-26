package com.aurora.suite;

import com.aurora.suite.controller.LoginController;
import com.aurora.suite.model.auth.User;
import com.aurora.suite.view.LoginView;

public class Main {
    public static void main(String[] args) {
        // Initialize user authentication model
        User user = new User();

        // Initialize the login view
        LoginView loginView = new LoginView();

        // Attach controller to handle login logic
        new LoginController(loginView, user);
    }
}
