package com.aurora.suite.model.rooms;

// Represents a Double room type, extends the base Room class
public class Double extends Room {

    public Double() {
        // Initialize with type, price, status, and default booker
        super("Double", 7500.0, "Available", "None");
    }
}
