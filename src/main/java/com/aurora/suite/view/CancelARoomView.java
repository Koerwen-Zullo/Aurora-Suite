package com.aurora.suite.view;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;
import com.aurora.suite.model.table.Table;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// View panel for cancelling a room booking
public class CancelARoomView extends JPanel {

    private JTextField roomNumberField;
    private JTextField bookerNameField;
    private JButton cancelButton;
    private JButton cancelReturnButton;
    private JTable roomsTable;

    public CancelARoomView(JPanel parentCardPanel) {
        buildCancelARoomViewUi();
    }

    // Build the UI components and layout
    public void buildCancelARoomViewUi() {
        setLayout(new BorderLayout());

        // Input fields and buttons
        roomNumberField = new JTextField(15);
        bookerNameField = new JTextField(15);
        cancelButton = new JButton("Cancel Room");
        cancelReturnButton = new JButton("Return");

        // --- Title Label (NORTH) ---
        JLabel title = new JLabel("Aurora Suites", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 60));
        add(title, BorderLayout.NORTH);

        // --- Rooms Table (CENTER) ---
        List<Room> rooms = RoomDatabase.getRooms();
        roomsTable = Table.createRoomTable(rooms);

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

        // --- Input/Button Panel (SOUTH) ---
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Room Number row
        JLabel roomNumberLabel = new JLabel("Room Number: ");
        roomNumberLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        inputPanel.add(roomNumberLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(roomNumberField, gbc);

        // Booker Name row  ✅ FIX IS HERE
        JLabel bookerNameLabel = new JLabel("Name of Booker: ");
        bookerNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0; // ← THIS LINE FIXES THE CENTER PUSH
        inputPanel.add(bookerNameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        inputPanel.add(bookerNameField, gbc);

        // Buttons row
        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        cancelButton.setPreferredSize(new Dimension(100, 30));
        cancelButton.setFocusable(false);
        cancelButton.setBorderPainted(false);
        buttonContainer.add(cancelButton);

        cancelReturnButton.setPreferredSize(new Dimension(100, 30));
        cancelReturnButton.setFocusable(false);
        cancelReturnButton.setBorderPainted(true);
        buttonContainer.add(cancelReturnButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(15, 5, 5, 5);
        inputPanel.add(buttonContainer, gbc);

        add(inputPanel, BorderLayout.SOUTH);
    }

    // --- Getters and setters ---
    public String getRoomNumber() { return roomNumberField.getText(); }
    public void setRoomNumber(String roomNumber) {
        roomNumberField.setText(roomNumber);
        roomNumberField.requestFocusInWindow();
    }

    public String getBookerName() { return bookerNameField.getText(); }
    public void setBookerName(String bookerName) {
        bookerNameField.setText(bookerName);
    }

    public JButton getCancelReturnButton() { return cancelReturnButton; }
    public JButton getCancelButton() { return cancelButton; }
    public JTable getRoomsTable() { return roomsTable; }
}
