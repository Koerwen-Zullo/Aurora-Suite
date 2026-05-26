package com.aurora.suite.model.rooms;

// Represents a Single room type, extends the base Room class
public class Single extends Room {

    public Single() {
        // Initialize with type, price, status, and default booker
        super("Single", 5000.0, "Available", "None");
    }
}
