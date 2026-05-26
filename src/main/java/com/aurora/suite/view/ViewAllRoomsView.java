package com.aurora.suite.view;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;
import com.aurora.suite.model.rooms.roomtimer.RoomTimer;
import com.aurora.suite.model.table.Table;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// View panel to display all rooms in a table
public class ViewAllRoomsView extends JPanel {

    private JButton returnBtn; // Button to go back to main menu

    public ViewAllRoomsView(JPanel parentCardPanel) {
        buildViewAllRoomsUi();
    }

    public void buildViewAllRoomsUi() {
        setLayout(new BorderLayout());

        // --- Return button ---
        returnBtn = new JButton("Return");

        // --- Title at the top ---
        JLabel title = new JLabel("Aurora Suites", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 60));
        add(title, BorderLayout.NORTH);

        // --- Rooms table in the center ---
        List<Room> rooms = RoomDatabase.getRooms();
        JTable roomsTable = Table.createRoomTable(rooms);

        // Register table for live timer updates
        RoomTimer.registerTable(roomsTable);

        // Table appearance settings
        roomsTable.setRowSelectionAllowed(false);
        roomsTable.setColumnSelectionAllowed(false);
        roomsTable.setCellSelectionEnabled(false);
        roomsTable.setFocusable(false);
        roomsTable.getTableHeader().setReorderingAllowed(false);
        roomsTable.setFont(new Font("Arial", Font.PLAIN, 16));
        roomsTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(roomsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        scrollPane.getVerticalScrollBar().setUnitIncrement(3);
        scrollPane.getViewport().setScrollMode(JViewport.BACKINGSTORE_SCROLL_MODE);

        add(scrollPane, BorderLayout.CENTER);

        // --- Bottom panel with return button ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        returnBtn.setPreferredSize(new Dimension(100, 30));
        returnBtn.setFocusable(false);
        returnBtn.setBorderPainted(true);
        bottomPanel.add(returnBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Getter for controller to attach listener
    public JButton getReturnBtn() {
        return returnBtn;
    }
}
