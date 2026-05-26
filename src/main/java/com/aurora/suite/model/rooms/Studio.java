package com.aurora.suite.model.rooms;

// Represents a Studio room type, extends the base Room class
public class Studio extends Room {

    public Studio() {
        // Initialize with type, price, status, and default booker
        super("Deluxe Studio", 12000.0, "Available", "None");
    }
}
