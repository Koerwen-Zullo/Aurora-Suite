package com.aurora.suite.controller;

import com.aurora.suite.model.cancelling.CancellingLogic;
import com.aurora.suite.model.logs.LogsList;
import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;
import com.aurora.suite.model.rooms.roomtimer.RoomTimer;
import com.aurora.suite.view.CancelARoomView;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CancelARoomController {
    private final CancelARoomView cancelARoomView;

    public CancelARoomController(CancelARoomView cancelARoomView, JPanel parentCardPanel) {
        this.cancelARoomView = cancelARoomView;

        // Return to main menu card
        cancelARoomView.getCancelReturnButton().addActionListener(e -> {
            CardLayout cl = (CardLayout) parentCardPanel.getLayout();
            cl.show(parentCardPanel, "mainMenu");
        });

        // Cancel booking handler
        cancelARoomView.getCancelButton().addActionListener(e -> {
            handleCancelBooking();
        });
    }

    private void handleCancelBooking() {
        int roomNumber;
        try {
            // Validate user room input
            roomNumber = Integer.parseInt(cancelARoomView.getRoomNumber().strip());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(cancelARoomView, "Please enter a valid room number!");
            return;
        }

        String bookerName = cancelARoomView.getBookerName().strip();

        // Confirm room exists and booker matches
        if (CancellingLogic.authenticateCancelRoom(roomNumber, bookerName)) {
            Room bookedRoom = RoomDatabase.getRooms().stream()
                    .filter(r -> r.getRoomNumber() == roomNumber)
                    .findFirst()
                    .orElse(null);

            if (bookedRoom != null) {

                // Reset room to available state
                bookedRoom.setRoomBooker("None");
                bookedRoom.setRoomStatus("Available");

                // Stop timer for cancelled room and reset remaining time
                RoomTimer.stopTimer();
                bookedRoom.setRemainingSeconds(0);

                // Refresh timer cell in the table UI
                AbstractTableModel model =
                        (AbstractTableModel) cancelARoomView.getRoomsTable().getModel();

                int timerColumnIndex = 5;
                int rowIndex = RoomDatabase.getRooms().indexOf(bookedRoom);

                model.fireTableCellUpdated(rowIndex, timerColumnIndex);

                // Log cancellation event
                String dateTimeNow = LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                );

                LogsList.logsList.add(
                        "Room " + roomNumber + " has been cancelled at " + dateTimeNow
                );

                JOptionPane.showMessageDialog(
                        cancelARoomView,
                        "Room " + roomNumber + " booked for " + bookerName + " has been cancelled."
                );

                // Re-register table to ensure timers display properly
                RoomTimer.registerTable(cancelARoomView.getRoomsTable());

                model.fireTableDataChanged();
                clearUserInput();
            }

        } else {
            // Invalid room or mismatched booker name
            JOptionPane.showMessageDialog(cancelARoomView, "Room not found or arguments don't match.");
            clearUserInput();
        }
    }

    // Clears input fields in the view
    private void clearUserInput() {
        cancelARoomView.setRoomNumber("");
        cancelARoomView.setBookerName("");
    }
}
