package com.parkinglot.models;

import com.parkinglot.enums.SlotType;
import com.parkinglot.enums.SlotStatus;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a floor in the multilevel parking lot
 */
public class ParkingFloor {
    private int floorNumber;
    private List<ParkingSlot> slots;

    public ParkingFloor(int floorNumber, int smallSlots, int mediumSlots, int largeSlots) {
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();

        // Create small slots
        for (int i = 1; i <= smallSlots; i++) {
            String slotNumber = floorNumber + "-S-" + i;
            slots.add(new ParkingSlot(slotNumber, SlotType.SMALL, floorNumber));
        }

        // Create medium slots
        for (int i = 1; i <= mediumSlots; i++) {
            String slotNumber = floorNumber + "-M-" + i;
            slots.add(new ParkingSlot(slotNumber, SlotType.MEDIUM, floorNumber));
        }

        // Create large slots
        for (int i = 1; i <= largeSlots; i++) {
            String slotNumber = floorNumber + "-L-" + i;
            slots.add(new ParkingSlot(slotNumber, SlotType.LARGE, floorNumber));
        }
    }

    public ParkingSlot getAvailableSlotByType(SlotType slotType) {
        for (ParkingSlot slot : slots) {
            if (slot.getStatus() == SlotStatus.AVAILABLE && slot.getSlotType() == slotType) {
                return slot;
            }
        }
        return null;
    }

    public ParkingSlot getAvailableSlotForVehicle(Vehicle vehicle) {
        List<SlotType> compatibleTypes = vehicle.getCompatibleSlotTypes();

        // Try to find slot in priority order: prefer smallest suitable slot
        for (SlotType slotType : compatibleTypes) {
            ParkingSlot slot = getAvailableSlotByType(slotType);
            if (slot != null) {
                return slot;
            }
        }
        return null;
    }

    public int getSlotCountByType(SlotType slotType) {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.getSlotType() == slotType) {
                count++;
            }
        }
        return count;
    }

    public int getAvailableCountByType(SlotType slotType) {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (slot.getSlotType() == slotType && slot.getStatus() == SlotStatus.AVAILABLE) {
                count++;
            }
        }
        return count;
    }

    // Getters
    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    @Override
    public String toString() {
        return "ParkingFloor{" +
                "floorNumber=" + floorNumber +
                ", totalSlots=" + slots.size() +
                '}';
    }
}
