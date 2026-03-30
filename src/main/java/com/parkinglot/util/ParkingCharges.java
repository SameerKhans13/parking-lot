package com.parkinglot.util;

import com.parkinglot.enums.SlotType;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages parking charges for different slot types
 */
public class ParkingCharges {
    private Map<SlotType, Integer> hourlyRates;

    public ParkingCharges() {
        this.hourlyRates = new HashMap<>();
        // Initialize default rates
        hourlyRates.put(SlotType.SMALL, 50);    // ₹50/hour for bikes
        hourlyRates.put(SlotType.MEDIUM, 100);  // ₹100/hour for cars
        hourlyRates.put(SlotType.LARGE, 200);   // ₹200/hour for buses
    }

    public int getHourlyRate(SlotType slotType) {
        if (!hourlyRates.containsKey(slotType)) {
            throw new IllegalArgumentException("Unknown slot type: " + slotType);
        }
        return hourlyRates.get(slotType);
    }

    public void setHourlyRate(SlotType slotType, int rate) {
        if (!hourlyRates.containsKey(slotType)) {
            throw new IllegalArgumentException("Unknown slot type: " + slotType);
        }
        hourlyRates.put(slotType, rate);
    }

    public Map<SlotType, Integer> getAllRates() {
        return new HashMap<>(hourlyRates);
    }
}
