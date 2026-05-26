package com.aurora.suite.model.rooms;

import com.aurora.suite.model.rooms.roomtimer.TimeTrackable;

// Abstract base class for all room types
public abstract class Room implements TimeTrackable {

    protected static int counter = 100;      // Auto-increment room number
    private int remainingSeconds = 0;         // Countdown timer for the room

    protected int roomNumber;
    protected String roomType;
    protected double roomPrice;
    protected String roomStatus;
    protected String roomBooker;

    // Constructor initializes room details
    public Room(String roomType, double roomPrice, String roomStatus, String roomBooker) {
        this.roomNumber = counter++;
        this.roomType = roomType;
        this.roomPrice = roomPrice;
        this.roomStatus = roomStatus;
        this.roomBooker = roomBooker;
    }

    // --- Getters ---
    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getRoomPrice() { return roomPrice; }
    public String getRoomStatus() { return roomStatus; }
    public String getRoomBooker() { return roomBooker; }

    // --- Setters ---
    public void setRoomStatus(String status) { this.roomStatus = status; }
    public void setRoomBooker(String booker) { this.roomBooker = booker; }

    // Resets the static counter (for testing or initialization)
    public static void resetCounter() { counter = 100; }

    // --- TimeTrackable interface methods ---
    @Override
    public int getRemainingSeconds() { return remainingSeconds; }

    @Override
    public void setRemainingSeconds(int remainingSeconds) { this.remainingSeconds = remainingSeconds; }

    @Override
    public void tick() { if (remainingSeconds > 0) remainingSeconds--; }

    @Override
    public boolean isTimeUp() { return remainingSeconds <= 0; }

    // Formats seconds into HH:MM:SS string
    public static String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
