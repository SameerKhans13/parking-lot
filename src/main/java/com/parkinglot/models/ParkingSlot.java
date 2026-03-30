package com.parkinglot.models;

import com.parkinglot.enums.SlotType;
import com.parkinglot.enums.SlotStatus;

/**
 * Represents a single parking slot in the lot
 */
public class ParkingSlot {
    private String slotNumber;
    private SlotType slotType;
    private int floorNumber;
    private SlotStatus status;
    private String vehicleLicensePlate;

    public ParkingSlot(String slotNumber, SlotType slotType, int floorNumber) {
        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.floorNumber = floorNumber;
        this.status = SlotStatus.AVAILABLE;
        this.vehicleLicensePlate = null;
    }

    public boolean isAvailable() {
        return status == SlotStatus.AVAILABLE;
    }

    public boolean isCompatibleWithVehicle(Vehicle vehicle) {
        return vehicle.getCompatibleSlotTypes().contains(this.slotType);
    }

    public void occupySlot(String vehicleLicensePlate) {
        if (!isAvailable()) {
            throw new IllegalStateException("Slot " + slotNumber + " is already occupied");
        }
        this.status = SlotStatus.OCCUPIED;
        this.vehicleLicensePlate = vehicleLicensePlate;
    }

    public void vacateSlot() {
        if (isAvailable()) {
            throw new IllegalStateException("Slot " + slotNumber + " is already vacant");
        }
        this.status = SlotStatus.AVAILABLE;
        this.vehicleLicensePlate = null;
    }

    // Getters
    public String getSlotNumber() {
        return slotNumber;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public String getVehicleLicensePlate() {
        return vehicleLicensePlate;
    }

    @Override
    public String toString() {
        return "ParkingSlot{" +
                "slotNumber='" + slotNumber + '\'' +
                ", slotType=" + slotType +
                ", floorNumber=" + floorNumber +
                ", status=" + status +
                '}';
    }
}
