package com.aurora.suite.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

// Login window for Aurora Suites
public class LoginView extends JFrame {

    // Input fields
    JTextField userField = new JTextField();
    JPasswordField passField = new JPasswordField();

    // Buttons
    private final JButton loginBtn = new JButton("Login");
    private final JButton exitBtn = new JButton("Exit");

    public LoginView() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 210);
        setResizable(false);
        setLocationRelativeTo(null);

        // Root panel with vertical layout
        JPanel rootPanel = new JPanel();
        rootPanel.setLayout(new BoxLayout(rootPanel, BoxLayout.Y_AXIS));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // Title label
        JLabel title = new JLabel("Aurora Suites");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        rootPanel.add(title);
        rootPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Username input row
        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.X_AXIS));
        userPanel.add(new JLabel("Username: "));
        userPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        userField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        userPanel.add(userField);
        rootPanel.add(userPanel);
        rootPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Password input row
        JPanel passPanel = new JPanel();
        passPanel.setLayout(new BoxLayout(passPanel, BoxLayout.X_AXIS));
        passPanel.add(new JLabel("Password: "));
        passPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        passPanel.add(passField);
        rootPanel.add(passPanel);
        rootPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Buttons row
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.add(Box.createHorizontalGlue());
        buttonPanel.add(loginBtn);
        buttonPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonPanel.add(exitBtn);
        rootPanel.add(buttonPanel);

        add(rootPanel);
        setVisible(true);
    }

    // --- Getters for controller ---
    public String getUsername() { return userField.getText(); }
    public String getPassword() { return new String(passField.getPassword()); }

    // --- Setters for resetting input ---
    public void setUsername(String username) { userField.setText(username); userField.requestFocusInWindow(); }
    public void setPassword(String password) { passField.setText(password); }

    // --- Button accessors ---
    public JButton getLoginButton() { return loginBtn; }
    public JButton getExitButton() { return exitBtn; }

    // Add listener for login and exit buttons
    public void addLoginListener(ActionListener listener) {
        loginBtn.addActionListener(listener);
        exitBtn.addActionListener(listener);
    }
}
