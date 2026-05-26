package com.aurora.suite.view;

import javax.swing.*;
import java.awt.*;

// Main menu window containing navigation buttons for Aurora Suites
public class MainMenuView extends JFrame {

    // Navigation buttons
    private JButton viewAllRoomsBtn;
    private JButton bookARoomBtn;
    private JButton cancelARoomBtn;
    private JButton viewAllLogsBtn;
    private JButton exitBtn;

    // Card panel for switching between views
    private JPanel cardPanel;

    public MainMenuView() {
        buildMainMenuUi();
    }

    public void buildMainMenuUi() {
        setTitle("Aurora Suites");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.BLACK);

        // Panel to center vertical layout
        JPanel panel = new JPanel(new GridBagLayout());

        // Initialize buttons
        viewAllRoomsBtn = new JButton("View All Rooms");
        bookARoomBtn = new JButton("Book A Room");
        cancelARoomBtn = new JButton("Cancel A Room");
        viewAllLogsBtn = new JButton("View Logs");
        exitBtn = new JButton("Exit");

        // Vertical panel with title and buttons
        JPanel verticalPanel = new JPanel();
        verticalPanel.setLayout(new BoxLayout(verticalPanel, BoxLayout.Y_AXIS));

        // Title label
        JLabel mainMenuTitle = new JLabel("Aurora Suites");
        mainMenuTitle.setFont(new Font("Arial", Font.BOLD, 60));
        mainMenuTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        verticalPanel.add(mainMenuTitle);

        // Add buttons with spacing and alignment
        JButton[] buttons = {viewAllRoomsBtn, bookARoomBtn, cancelARoomBtn, viewAllLogsBtn, exitBtn};
        for (JButton btn : buttons) {
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            btn.setPreferredSize(new Dimension(300, 200));
            btn.setFocusable(false);
            btn.setBorderPainted(true);
            verticalPanel.add(btn);
            verticalPanel.add(Box.createVerticalStrut(10));
        }

        verticalPanel.add(Box.createVerticalGlue()); // fills remaining space at bottom

        // Center vertical panel with GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(verticalPanel, gbc);

        // Card panel for switching views
        cardPanel = new JPanel(new CardLayout());
        cardPanel.add(panel, "mainMenu");
        cardPanel.add(new ViewAllRoomsView(cardPanel), "viewAllRooms");
        cardPanel.add(new BookARoomView(cardPanel), "bookARoom");
        cardPanel.add(new CancelARoomView(cardPanel), "cancelARoom");
        cardPanel.add(new ViewAllLogsView(cardPanel), "viewAllLogs");

        add(cardPanel);
    }

    // --- Getters for Controller ---
    public JButton getViewAllRoomsBtn() { return viewAllRoomsBtn; }
    public JButton getBookARoomBtn() { return bookARoomBtn; }
    public JButton getCancelARoomBtn() { return cancelARoomBtn; }
    public JButton getViewAllLogsBtn() { return viewAllLogsBtn; }
    public JButton getExitBtn() { return exitBtn; }
    public JPanel getCardPanel() { return cardPanel; }
}
