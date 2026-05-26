package com.aurora.suite.model.rooms.roomdatabase;

import com.aurora.suite.model.rooms.Room;
import com.aurora.suite.model.rooms.Single;
import com.aurora.suite.model.rooms.Double;
import com.aurora.suite.model.rooms.Studio;
import com.aurora.suite.model.rooms.Suite;

import java.util.ArrayList;
import java.util.List;

public class RoomDatabase {

    // Static list storing all rooms
    private static final List<Room> rooms = new ArrayList<>();

    static {
        // Initialize sample rooms: 5 of each type
        for (int i = 0; i < 5; i++) rooms.add(new Single());
        for (int i = 0; i < 5; i++) rooms.add(new Double());
        for (int i = 0; i < 5; i++) rooms.add(new Studio());
        for (int i = 0; i < 5; i++) rooms.add(new Suite());
    }

    // Provides access to all rooms
    public static List<Room> getRooms() {
        return rooms;
    }
}
