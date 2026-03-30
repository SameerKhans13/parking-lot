package com.parkinglot.enums;

/**
 * Defines the status of a parking slot
 */
public enum SlotStatus {
    AVAILABLE("AVAILABLE"),
    OCCUPIED("OCCUPIED");

    private final String value;

    SlotStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
