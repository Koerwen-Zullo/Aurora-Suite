package com.aurora.suite.view;

import com.aurora.suite.model.logs.LogsList;

import javax.swing.*;
import java.awt.*;

// View panel to display all log entries for Aurora Suites
public class ViewAllLogsView extends JPanel {

    private JButton viewAllLogsReturnBtn; // Button to return to main menu
    private JTextArea logsArea;            // Text area to display logs

    public ViewAllLogsView(JPanel parentCardPanel) {
        buildViewAllLogsViewUi();
    }

    public void buildViewAllLogsViewUi() {
        setLayout(new BorderLayout());

        // --- Title (top) ---
        JLabel title = new JLabel("Aurora Suites", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 60));
        add(title, BorderLayout.NORTH);

        // --- Logs display (center) ---
        logsArea = new JTextArea();
        logsArea.setFont(new Font("Arial", Font.BOLD, 20));
        logsArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(logsArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        // Populate logs from LogsList
        for (String log : LogsList.logsList) {
            logsArea.append(log + "\n");
        }

        add(scrollPane, BorderLayout.CENTER);

        // --- Return button (bottom) ---
        viewAllLogsReturnBtn = new JButton("Return");
        viewAllLogsReturnBtn.setPreferredSize(new Dimension(100, 30));
        viewAllLogsReturnBtn.setFocusable(false);
        viewAllLogsReturnBtn.setBorderPainted(true);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        bottomPanel.add(viewAllLogsReturnBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Getter for controller to attach action listener
    public JButton getViewAllLogsReturnBtn() {
        return viewAllLogsReturnBtn;
    }

    // Refreshes logsArea to show current logs
    public void refreshLogs() {
        logsArea.setText(""); // clear existing logs
        for (String log : LogsList.logsList) {
            logsArea.append(log + "\n");
        }
    }
}
