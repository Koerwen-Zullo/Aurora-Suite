package com.aurora.suite.controller;

import com.aurora.suite.view.MainMenuView;
import com.aurora.suite.view.ViewAllLogsView;

import java.awt.*;

public class MainMenuController {
    private final MainMenuView mainMenuView;

    public MainMenuController(MainMenuView mainMenuView, ViewAllLogsView viewAllLogsView) {
        this.mainMenuView = mainMenuView;

        // Navigation to each module via card layout
        mainMenuView.getViewAllRoomsBtn().addActionListener(e -> showCard("viewAllRooms"));
        mainMenuView.getBookARoomBtn().addActionListener(e -> showCard("bookARoom"));
        mainMenuView.getCancelARoomBtn().addActionListener(e -> showCard("cancelARoom"));

        // Refresh logs before displaying the logs screen
        mainMenuView.getViewAllLogsBtn().addActionListener(e -> {
            viewAllLogsView.refreshLogs();
            showCard("viewAllLogs");
        });

        // Close application
        mainMenuView.getExitBtn().addActionListener(e -> System.exit(0));
    }

    // Switches the visible card in the main menu
    private void showCard(String cardName) {
        CardLayout cl = (CardLayout) mainMenuView.getCardPanel().getLayout();
        cl.show(mainMenuView.getCardPanel(), cardName);
    }
}
