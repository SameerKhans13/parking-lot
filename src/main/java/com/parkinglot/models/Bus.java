package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bus vehicle
 */
public class Bus extends Vehicle {

    public Bus(String licensePlate, String color, String model) {
        super(licensePlate, color, model);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.BUS;
    }

    /**
     * Buses can only park in large slots
     */
    @Override
    public List<SlotType> getCompatibleSlotTypes() {
        return Collections.singletonList(SlotType.LARGE);
    }
}
