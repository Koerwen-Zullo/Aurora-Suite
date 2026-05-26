package com.aurora.suite.model.rooms.roomtimer;

// Interface for objects that track time/countdown
public interface TimeTrackable {

    // Returns the remaining time in seconds
    int getRemainingSeconds();

    // Sets the remaining time in seconds
    void setRemainingSeconds(int seconds);

    // Decrements the remaining time by 1 second
    void tick();

    // Checks if the timer has reached zero
    boolean isTimeUp();
}
