package com.aurora.suite.controller;

import com.aurora.suite.view.ViewAllRoomsView;

import javax.swing.*;
import java.awt.*;

public class ViewAllRoomsController {

    public ViewAllRoomsController(ViewAllRoomsView viewAllRoomsView, JPanel parentCardPanel) {

        // Return to main menu card
        viewAllRoomsView.getReturnBtn().addActionListener(e -> {
            CardLayout cl = (CardLayout) parentCardPanel.getLayout();
            cl.show(parentCardPanel, "mainMenu");
        });
    }
}
