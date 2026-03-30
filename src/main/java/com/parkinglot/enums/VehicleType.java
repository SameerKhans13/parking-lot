package com.parkinglot.enums;

/**
 * Defines the types of vehicles supported by the parking lot system
 */
public enum VehicleType {
    BIKE("BIKE"),
    CAR("CAR"),
    BUS("BUS");

    private final String value;

    VehicleType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
