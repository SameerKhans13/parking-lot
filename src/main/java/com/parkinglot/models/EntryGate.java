package com.parkinglot.models;

/**
 * Represents an entry gate to the parking lot
 */
public class EntryGate {
    private String gateId;
    private String location;
    private int floorNumber;

    public EntryGate(String gateId, String location, int floorNumber) {
        this.gateId = gateId;
        this.location = location;
        this.floorNumber = floorNumber;
    }

    // Getters
    public String getGateId() {
        return gateId;
    }

    public String getLocation() {
        return location;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    @Override
    public String toString() {
        return "EntryGate{" +
                "gateId='" + gateId + '\'' +
                ", location='" + location + '\'' +
                ", floorNumber=" + floorNumber +
                '}';
    }
}
