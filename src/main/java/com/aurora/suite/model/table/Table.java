package com.aurora.suite.model.table;

import com.aurora.suite.model.rooms.Room;

import javax.swing.*;
import java.util.List;

// Utility class to create JTables for rooms
public class Table {

    // Returns a JTable displaying the provided list of Room objects
    public static JTable createRoomTable(List<Room> rooms) {
        return new JTable(new RoomTableModel(rooms));
    }
}
