package com.parkinglot.enums;

/**
 * Defines the types of parking slots available in the parking lot
 */
public enum SlotType {
    SMALL("SMALL"),      // For 2-wheelers
    MEDIUM("MEDIUM"),    // For cars
    LARGE("LARGE");      // For buses

    private final String value;

    SlotType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
