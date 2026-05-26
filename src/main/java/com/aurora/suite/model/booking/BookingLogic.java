package com.aurora.suite.model.booking;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;

public class BookingLogic {

    // Checks if a room with the given number exists in the database
    public static boolean authenticateBookRoom(int roomNumber) {
        for (Room r : RoomDatabase.getRooms()) {
            if (r.getRoomNumber() == roomNumber) {
                return true; // Room found
            }
        }
        return false; // No matching room
    }
}
