package com.aurora.suite.controller;

import com.aurora.suite.model.auth.User;
import com.aurora.suite.view.*;

import javax.swing.*;

public class LoginController {
    private final LoginView loginView;
    private final User user;

    public LoginController(LoginView view, User user) {
        this.loginView = view;
        this.user = user;

        // Listen for login or exit button actions
        this.loginView.addLoginListener(e -> {
            Object source = e.getSource();
            if (source == loginView.getLoginButton()) {
                handleLogin();
            } else if (source == loginView.getExitButton()) {
                System.exit(0);
            }
        });
    }

    private void handleLogin() {
        String username = loginView.getUsername();
        String password = loginView.getPassword();

        // Authenticate user credentials
        if (user.authenticate(username, password)) {
            loginView.dispose(); // Close login window

            // Initialize main menu and feature views
            MainMenuView mainMenuView = new MainMenuView();
            ViewAllRoomsView viewAllRoomsView = new ViewAllRoomsView(mainMenuView.getCardPanel());
            BookARoomView bookARoomView = new BookARoomView(mainMenuView.getCardPanel());
            CancelARoomView cancelARoomView = new CancelARoomView(mainMenuView.getCardPanel());
            ViewAllLogsView viewAllLogsView = new ViewAllLogsView(mainMenuView.getCardPanel());

            // Add views to the card panel for navigation
            mainMenuView.getCardPanel().add(viewAllRoomsView, "viewAllRooms");
            mainMenuView.getCardPanel().add(bookARoomView, "bookARoom");
            mainMenuView.getCardPanel().add(cancelARoomView, "cancelARoom");
            mainMenuView.getCardPanel().add(viewAllLogsView, "viewAllLogs");

            // Initialize controllers for each view
            new MainMenuController(mainMenuView, viewAllLogsView);
            new ViewAllRoomsController(viewAllRoomsView, mainMenuView.getCardPanel());
            new BookARoomController(bookARoomView, mainMenuView.getCardPanel());
            new CancelARoomController(cancelARoomView, mainMenuView.getCardPanel());
            new ViewAllLogsController(viewAllLogsView, mainMenuView.getCardPanel());

            mainMenuView.setVisible(true);

        } else {
            // Login failed: show error and clear inputs
            JOptionPane.showMessageDialog(
                    loginView,
                    "Invalid username or password. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            loginView.setUsername("");
            loginView.setPassword("");
        }
    }
}
