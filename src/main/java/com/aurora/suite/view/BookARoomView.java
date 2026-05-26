package com.aurora.suite.view;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;
import com.aurora.suite.model.table.Table;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// View panel for booking a room
public class BookARoomView extends JPanel {
    private JTextField roomNumberField;
    private JTextField bookerNameField;
    private JButton bookButton;
    private JButton returnButton;
    private JTable roomsTable;
    private JTextField bookingHoursField;

    public BookARoomView(JPanel parentCardPanel) {
        buildBookARoomUi();
    }

    // Build the UI components and layout
    public void buildBookARoomUi() {
        setLayout(new BorderLayout());

        // Input fields and buttons
        bookButton = new JButton("Book Room");
        returnButton = new JButton("Return");
        bookerNameField = new JTextField(15);
        roomNumberField = new JTextField(15);
        bookingHoursField = new JTextField(15);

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

        // Room Number
        JLabel roomNumberLabel = new JLabel("Room Number: ");
        roomNumberLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0.0;
        inputPanel.add(roomNumberLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        inputPanel.add(roomNumberField, gbc);

        // Booker Name
        JLabel bookerNameLabel = new JLabel("Name of Booker: ");
        bookerNameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0.0; gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(bookerNameLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        inputPanel.add(bookerNameField, gbc);

        // Booking Hours
        JLabel bookingHoursLabel = new JLabel("Booking Hours: ");
        bookingHoursLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST; gbc.weightx = 0.0; gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(bookingHoursLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        inputPanel.add(bookingHoursField, gbc);

        // Buttons
        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        bookButton.setPreferredSize(new Dimension(100, 30));
        bookButton.setFocusable(false);
        bookButton.setBorderPainted(true);
        buttonContainer.add(bookButton);

        returnButton.setPreferredSize(new Dimension(100, 30));
        returnButton.setFocusable(false);
        returnButton.setBorderPainted(true);
        buttonContainer.add(returnButton);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.SOUTHEAST; gbc.fill = GridBagConstraints.NONE;
        inputPanel.add(buttonContainer, gbc);

        add(inputPanel, BorderLayout.SOUTH);
    }

    // --- Getters and setters for input fields and buttons ---
    public String getRoomNumber() { return roomNumberField.getText(); }
    public void setRoomNumber(String roomNumber) { roomNumberField.setText(roomNumber); roomNumberField.requestFocusInWindow(); }
    public String getBookerName() { return bookerNameField.getText(); }
    public void setBookerName(String bookerName) { bookerNameField.setText(bookerName); }
    public String getBookingHours() { return bookingHoursField.getText(); }
    public void setBookingHours(String bookingHours) { bookingHoursField.setText(bookingHours); }
    public JButton getReturnBtn() { return returnButton; }
    public JButton getBookButton() { return bookButton; }
    public JTable getRoomsTable() { return roomsTable; }
}
