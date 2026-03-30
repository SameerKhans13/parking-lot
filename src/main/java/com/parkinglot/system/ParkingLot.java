package com.parkinglot.system;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.*;
import com.parkinglot.util.ParkingCharges;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Main ParkingLot system class that orchestrates all parking lot operations
 */
public class ParkingLot {
    private String name;
    private List<ParkingFloor> floors;
    private ParkingCharges parkingCharges;
    private Map<Integer, ParkingTicket> activeTickets;
    private Map<String, EntryGate> entryGates;

    public ParkingLot(String name, int numberOfFloors) {
        this.name = name;
        this.floors = new ArrayList<>();
        this.parkingCharges = new ParkingCharges();
        this.activeTickets = new HashMap<>();
        this.entryGates = new HashMap<>();

        // Initialize floors with default slot distribution
        for (int i = 1; i <= numberOfFloors; i++) {
            floors.add(new ParkingFloor(i, 5, 10, 5));
        }
    }

    public void registerEntryGate(EntryGate entryGate) {
        entryGates.put(entryGate.getGateId(), entryGate);
    }

    /**
     * Parks a vehicle in the parking lot
     *
     * @param vehicle Vehicle to park
     * @param entryTime Entry time
     * @param requestedSlotType Requested slot type (can be null)
     * @param entryGateId Entry gate ID
     * @return ParkingTicket if successful, null if no slot available
     */
    public ParkingTicket park(Vehicle vehicle, LocalDateTime entryTime, SlotType requestedSlotType, String entryGateId) {
        if (!entryGates.containsKey(entryGateId)) {
            throw new IllegalArgumentException("Invalid entry gate: " + entryGateId);
        }

        EntryGate entryGate = entryGates.get(entryGateId);
        int startingFloor = entryGate.getFloorNumber();

        // Find nearest available compatible slot
        ParkingSlot parkingSlot = findNearestAvailableSlot(vehicle, startingFloor);

        if (parkingSlot == null) {
            System.out.println("No available slot for " + vehicle.getVehicleType().getValue() +
                             " (" + vehicle.getLicensePlate() + ")");
            return null;
        }

        // Occupy the slot
        parkingSlot.occupySlot(vehicle.getLicensePlate());

        // Create and store ticket
        ParkingTicket ticket = new ParkingTicket(vehicle, parkingSlot, entryTime, entryGateId);
        activeTickets.put(ticket.getTicketId(), ticket);

        return ticket;
    }

    /**
     * Finds the nearest available slot compatible with the vehicle
     * Searches from starting floor outward (up and down)
     *
     * @param vehicle Vehicle to find slot for
     * @param startingFloor Floor to start searching from
     * @return Available ParkingSlot or null if none found
     */
    private ParkingSlot findNearestAvailableSlot(Vehicle vehicle, int startingFloor) {
        int totalFloors = floors.size();

        for (int distance = 0; distance < totalFloors; distance++) {
            // Check floor above
            int floorAbove = startingFloor + distance;
            if (floorAbove >= 1 && floorAbove <= totalFloors) {
                ParkingSlot slot = floors.get(floorAbove - 1).getAvailableSlotForVehicle(vehicle);
                if (slot != null) {
                    return slot;
                }
            }

            // Check floor below
            int floorBelow = startingFloor - distance;
            if (floorBelow >= 1 && floorBelow <= totalFloors && distance > 0) {
                ParkingSlot slot = floors.get(floorBelow - 1).getAvailableSlotForVehicle(vehicle);
                if (slot != null) {
                    return slot;
                }
            }
        }

        return null;
    }

    /**
     * Processes vehicle exit and generates bill
     *
     * @param parkingTicket Parking ticket
     * @param exitTime Exit time
     * @return Bill details map
     */
    public Map<String, Object> exit(ParkingTicket parkingTicket, LocalDateTime exitTime) {
        int ticketId = parkingTicket.getTicketId();

        if (!activeTickets.containsKey(ticketId)) {
            throw new IllegalArgumentException("Invalid ticket: " + ticketId);
        }

        // Vacate the slot
        ParkingSlot parkingSlot = parkingTicket.getParkingSlot();
        parkingSlot.vacateSlot();

        // Generate bill
        Bill bill = new Bill(parkingTicket, exitTime, parkingCharges);
        Map<String, Object> billDetails = bill.calculateBillAmount();

        // Remove ticket from active tickets
        activeTickets.remove(ticketId);

        return billDetails;
    }

    /**
     * Returns current availability of parking slots
     *
     * @return Status map with availability information
     */
    public Map<String, Object> status() {
        Map<String, Object> statusInfo = new HashMap<>();
        statusInfo.put("parkingLot", name);
        statusInfo.put("totalFloors", floors.size());

        Map<String, Object> floorInfo = new LinkedHashMap<>();
        Map<String, Object> summary = new LinkedHashMap<>();

        Map<SlotType, Integer> totalAvailable = new HashMap<>();
        Map<SlotType, Integer> totalSlots = new HashMap<>();

        // Initialize counts
        for (SlotType type : SlotType.values()) {
            totalAvailable.put(type, 0);
            totalSlots.put(type, 0);
        }

        // Process each floor
        for (ParkingFloor floor : floors) {
            Map<String, Object> currentFloorInfo = new LinkedHashMap<>();

            for (SlotType slotType : SlotType.values()) {
                int available = floor.getAvailableCountByType(slotType);
                int total = floor.getSlotCountByType(slotType);

                Map<String, Object> slotInfo = new HashMap<>();
                slotInfo.put("available", available);
                slotInfo.put("total", total);

                currentFloorInfo.put(slotType.getValue(), slotInfo);

                totalAvailable.put(slotType, totalAvailable.get(slotType) + available);
                totalSlots.put(slotType, totalSlots.get(slotType) + total);
            }

            floorInfo.put("Floor " + floor.getFloorNumber(), currentFloorInfo);
        }

        statusInfo.put("floors", floorInfo);

        // Create summary
        for (SlotType slotType : SlotType.values()) {
            Map<String, Object> slotSummary = new HashMap<>();
            int total = totalSlots.get(slotType);
            int available = totalAvailable.get(slotType);
            slotSummary.put("available", available);
            slotSummary.put("total", total);
            slotSummary.put("occupied", total - available);

            summary.put(slotType.getValue(), slotSummary);
        }

        statusInfo.put("summary", summary);
        return statusInfo;
    }

    // Getters
    public String getName() {
        return name;
    }

    public List<ParkingFloor> getFloors() {
        return floors;
    }

    public ParkingCharges getParkingCharges() {
        return parkingCharges;
    }

    public Map<Integer, ParkingTicket> getActiveTickets() {
        return activeTickets;
    }

    @Override
    public String toString() {
        return "ParkingLot{" +
                "name='" + name + '\'' +
                ", floors=" + floors.size() +
                '}';
    }
}
