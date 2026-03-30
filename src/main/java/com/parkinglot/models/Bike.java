package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;
import java.util.Arrays;
import java.util.List;

/**
 * Represents a 2-wheeler/motorcycle vehicle
 */
public class Bike extends Vehicle {

    public Bike(String licensePlate, String color, String model) {
        super(licensePlate, color, model);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BIKE;
    }

    /**
     * Bikes can park in small, medium, or large slots
     */
    @Override
    public List<SlotType> getCompatibleSlotTypes() {
        return Arrays.asList(SlotType.SMALL, SlotType.MEDIUM, SlotType.LARGE);
    }
}
