package com.parkinglot.models;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a parking ticket generated when a vehicle enters
 */
public class ParkingTicket {
    private static int ticketCounter = 1000;
    private int ticketId;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private LocalDateTime entryTime;
    private String entryGateId;

    public ParkingTicket(Vehicle vehicle, ParkingSlot parkingSlot, LocalDateTime entryTime, String entryGateId) {
        this.ticketId = ++ticketCounter;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.entryTime = entryTime;
        this.entryGateId = entryGateId;
    }

    public Map<String, Object> getTicketDetails() {
        Map<String, Object> details = new HashMap<>();
        details.put("ticketId", ticketId);
        details.put("licensePlate", vehicle.getLicensePlate());
        details.put("vehicleType", vehicle.getVehicleType().getValue());
        details.put("slotNumber", parkingSlot.getSlotNumber());
        details.put("slotType", parkingSlot.getSlotType().getValue());
        details.put("floorNumber", parkingSlot.getFloorNumber());
        details.put("entryTime", entryTime.toString());
        details.put("entryGateId", entryGateId);
        return details;
    }

    // Getters
    public int getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public String getEntryGateId() {
        return entryGateId;
    }

    @Override
    public String toString() {
        return "ParkingTicket{" +
                "ticketId=" + ticketId +
                ", licensePlate='" + vehicle.getLicensePlate() + '\'' +
                ", slotNumber='" + parkingSlot.getSlotNumber() + '\'' +
                '}';
    }
}
