package com.aurora.suite.model.rooms.roomtimer;

import javax.swing.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

import com.aurora.suite.model.logs.LogsList;
import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;

public class RoomTimer {

    private static Timer timer; // Global timer for all rooms
    private static final List<JTable> registeredTables = new ArrayList<>(); // Tables to update

    // Register a JTable to refresh every second with room timer updates
    public static void registerTable(JTable table) {
        if (!registeredTables.contains(table)) {
            registeredTables.add(table);
        }
        startGlobalTimer();
    }

    // Starts the timer if not already running
    private static void startGlobalTimer() {
        if (timer != null) return;

        List<Room> rooms = RoomDatabase.getRooms();

        // Timer ticks every 1 second
        timer = new Timer(1000, e -> {
            for (Room r : rooms) {
                r.tick(); // Decrease remaining seconds

                // Check if room time is up and room is booked
                if (r.isTimeUp() && !r.getRoomBooker().equals("None")) {
                    r.setRoomStatus("Available");
                    r.setRoomBooker("None");

                    // Notify user
                    JOptionPane.showMessageDialog(
                            null,
                            "Room " + r.getRoomNumber() + " time is up!",
                            "Room Status",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // Log the expiration
                    String dateTimeNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    LogsList.logsList.add("Room " + r.getRoomNumber() + " time is up at " + dateTimeNow);
                }
            }

            // Update all registered tables
            for (JTable table : registeredTables) {
                ((AbstractTableModel) table.getModel()).fireTableRowsUpdated(0, rooms.size() - 1);
            }
        });

        timer.start();
    }

    // Stops the global timer
    public static void stopTimer() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }
}
