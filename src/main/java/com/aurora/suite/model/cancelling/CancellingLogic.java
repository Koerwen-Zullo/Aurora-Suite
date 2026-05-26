package com.aurora.suite.model.cancelling;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.roomdatabase.RoomDatabase;

public class CancellingLogic {

    // Verifies that the room exists and the booker name matches
    public static boolean authenticateCancelRoom(int roomNumber, String roomBooker) {
        for (Room r : RoomDatabase.getRooms()) {
            if (r.getRoomNumber() == roomNumber && r.getRoomBooker().equals(roomBooker)) {
                return true; // Valid cancellation
            }
        }
        return false; // No match found
    }
}
