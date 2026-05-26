package com.aurora.suite.model.rooms;

// Represents a Suite room type, extends the base Room class
public class Suite extends Room {

    public Suite() {
        // Initialize with type, price, status, and default booker
        super("Suite", 20000.0, "Available", "None");
    }
}
