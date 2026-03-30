package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;
import java.util.Arrays;
import java.util.List;

/**
 * Represents a 4-wheeler car vehicle
 */
public class Car extends Vehicle {

    public Car(String licensePlate, String color, String model) {
        super(licensePlate, color, model);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }

    /**
     * Cars can park in medium or large slots
     */
    @Override
    public List<SlotType> getCompatibleSlotTypes() {
        return Arrays.asList(SlotType.MEDIUM, SlotType.LARGE);
    }
}
