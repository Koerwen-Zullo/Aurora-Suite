package com.aurora.suite.model.table;

import com.aurora.suite.model.rooms.Room;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.text.NumberFormat;

// Table model for displaying Room objects in a JTable
public class RoomTableModel extends AbstractTableModel {

    private final List<Room> rooms;                   // List of rooms to display
    private final String[] columns = {                // Column headers
            "Room Number", "Type", "Price", "Status", "Booked By", "Remaining Time"
    };

    public RoomTableModel(List<Room> rooms) {
        this.rooms = rooms;
    }

    @Override
    public int getRowCount() {
        return rooms.size(); // Number of rooms
    }

    @Override
    public int getColumnCount() {
        return columns.length; // Number of columns
    }

    @Override
    public String getColumnName(int column) {
        return columns[column]; // Column header name
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Room r = rooms.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> r.getRoomNumber();
            case 1 -> r.getRoomType();
            case 2 -> NumberFormat.getCurrencyInstance().format(r.getRoomPrice());
            case 3 -> r.getRoomStatus();
            case 4 -> r.getRoomBooker();
            case 5 -> Room.formatTime(r.getRemainingSeconds());
            default -> null;
        };
    }
}
