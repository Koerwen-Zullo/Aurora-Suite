package com.aurora.suite.controller;

import com.aurora.suite.view.ViewAllLogsView;

import javax.swing.*;
import java.awt.*;

public class ViewAllLogsController {

    public ViewAllLogsController(ViewAllLogsView viewAllLogsView, JPanel parentCardPanel) {

        // Returns to main menu card
        viewAllLogsView.getViewAllLogsReturnBtn().addActionListener(e -> {
            CardLayout cl = (CardLayout) parentCardPanel.getLayout();
            cl.show(parentCardPanel, "mainMenu");
        });
    }

}
