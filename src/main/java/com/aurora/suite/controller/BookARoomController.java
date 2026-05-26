package com.aurora.suite.controller;

import com.aurora.suite.model.booking.BookingLogic;
import com.aurora.suite.model.logs.LogsList;
import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;
import com.aurora.suite.model.rooms.roomtimer.RoomTimer;
import com.aurora.suite.view.BookARoomView;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BookARoomController {
    private final BookARoomView bookARoomView;

    public BookARoomController(BookARoomView bookARoomView, JPanel parentCardPanel) {
        this.bookARoomView = bookARoomView;

        // Returns to main menu card
        bookARoomView.getReturnBtn().addActionListener(e -> {
            CardLayout cl = (CardLayout) parentCardPanel.getLayout();
            cl.show(parentCardPanel, "mainMenu");
        });

        // Handles room booking logic
        bookARoomView.getBookButton().addActionListener(e -> {
            handleBooking();
        });
    }

    private void handleBooking() {
        int roomNumber;

        // Reads and validates the room number input
        try {
            roomNumber = Integer.parseInt(bookARoomView.getRoomNumber().strip());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(bookARoomView, "Please enter a valid room number!");
            return;
        }

        // Reads the booker name input
        String bookerName = bookARoomView.getBookerName().strip();

        // Reads and validates the booking duration input
        int bookedRoomDuration;
        try {
            bookedRoomDuration = Integer.parseInt(bookARoomView.getBookingHours().strip());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(bookARoomView, "Please follow the required format. 3600");
            return;
        }

        // Verifies that the room exists and is eligible for booking
        if (!BookingLogic.authenticateBookRoom(roomNumber)) {
            JOptionPane.showMessageDialog(bookARoomView, "Room not found!");
            clearUserInput();
            return;
        }

        // Retrieves the room object from the database
        Room bookedRoom = RoomDatabase.getRooms().stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElse(null);

        if (bookedRoom == null) {
            JOptionPane.showMessageDialog(bookARoomView, "Room not found!");
            clearUserInput();
            return;
        }

        // Gets the remaining time and current booker of the room
        int secondsLeft = bookedRoom.getRemainingSeconds();
        String existingBooker = bookedRoom.getRoomBooker();

        // Handles first-time room booking
        if (secondsLeft == 0) {

            // Ensures a name is provided when booking a room
            if (bookerName.isEmpty()) {
                JOptionPane.showMessageDialog(bookARoomView, "Booker name cannot be empty!");
                return;
            }

            bookedRoom.setRoomBooker(bookerName);
            bookedRoom.setRoomStatus("Booked");
            bookedRoom.setRemainingSeconds(bookedRoomDuration);

            String dateTimeNow = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );

            LogsList.logsList.add(
                    "Room " + roomNumber + " booked for " + bookerName + " at " + dateTimeNow
            );

            JOptionPane.showMessageDialog(bookARoomView, "Room booked for " + bookerName);
            clearUserInput();
        }
        // Handles extending an existing booking
        else {

            // Ensures the room has a registered booker
            if (existingBooker == null || existingBooker.isBlank()) {
                JOptionPane.showMessageDialog(
                        bookARoomView,
                        "This room has no registered booker. Cannot extend time."
                );
                return;
            }

            // Ensures the same booker is extending the room
            if (bookerName.isEmpty() || !existingBooker.equalsIgnoreCase(bookerName)) {
                JOptionPane.showMessageDialog(
                        bookARoomView,
                        "Only the original booker can extend this room."
                );
                return;
            }

            bookedRoom.setRemainingSeconds(secondsLeft + bookedRoomDuration);

            String dateTimeNow = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );

            LogsList.logsList.add(
                    "Added " + bookedRoomDuration +
                            " seconds to room " + roomNumber + " at " + dateTimeNow
            );

            JOptionPane.showMessageDialog(
                    bookARoomView,
                    "Room " + roomNumber +
                            " time extended by " + bookedRoomDuration + " seconds"
            );

            clearUserInput();
        }

        // Updates the timer column in the table
        AbstractTableModel model =
                (AbstractTableModel) bookARoomView.getRoomsTable().getModel();

        int timerColumnIndex = 5;
        int rowIndex = RoomDatabase.getRooms().indexOf(bookedRoom);

        model.fireTableCellUpdated(rowIndex, timerColumnIndex);

        // Ensures room timers continue updating the table
        RoomTimer.registerTable(bookARoomView.getRoomsTable());
        model.fireTableDataChanged();
    }

    // Clears user input fields after booking
    private void clearUserInput() {
        bookARoomView.setRoomNumber("");
        bookARoomView.setBookerName("");
        bookARoomView.setBookingHours("");
    }
}
