package com.parkinglot.models;

import com.parkinglot.util.ParkingCharges;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a bill generated when a vehicle exits
 */
public class Bill {
    private static int billCounter = 2000;
    private int billId;
    private ParkingTicket parkingTicket;
    private LocalDateTime exitTime;
    private ParkingCharges parkingCharges;

    public Bill(ParkingTicket parkingTicket, LocalDateTime exitTime, ParkingCharges parkingCharges) {
        this.billId = ++billCounter;
        this.parkingTicket = parkingTicket;
        this.exitTime = exitTime;
        this.parkingCharges = parkingCharges;
    }

    public Map<String, Object> calculateBillAmount() {
        LocalDateTime entryTime = parkingTicket.getEntryTime();

        // Calculate parking duration in hours
        long secondsDifference = java.time.temporal.ChronoUnit.SECONDS.between(entryTime, exitTime);
        double parkingDurationHours = (double) secondsDifference / 3600;

        // Round up to nearest hour (minimum 1 hour charge)
        if (parkingDurationHours < 1) {
            parkingDurationHours = 1;
        } else {
            parkingDurationHours = Math.ceil(parkingDurationHours);
        }

        ParkingSlot slot = parkingTicket.getParkingSlot();
        int hourlyRate = parkingCharges.getHourlyRate(slot.getSlotType());
        double totalAmount = parkingDurationHours * hourlyRate;

        Map<String, Object> billDetails = new HashMap<>();
        billDetails.put("billId", billId);
        billDetails.put("ticketId", parkingTicket.getTicketId());
        billDetails.put("licensePlate", parkingTicket.getVehicle().getLicensePlate());
        billDetails.put("entryTime", entryTime.toString());
        billDetails.put("exitTime", exitTime.toString());
        billDetails.put("durationHours", (int) parkingDurationHours);
        billDetails.put("slotType", slot.getSlotType().getValue());
        billDetails.put("hourlyRate", hourlyRate);
        billDetails.put("totalAmount", (int) totalAmount);

        return billDetails;
    }

    // Getters
    public int getBillId() {
        return billId;
    }

    public ParkingTicket getParkingTicket() {
        return parkingTicket;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billId=" + billId +
                ", ticketId=" + parkingTicket.getTicketId() +
                '}';
    }
}
