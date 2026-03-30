package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;
import java.util.List;

/**
 * Abstract base class for all vehicles in the parking lot
 */
public abstract class Vehicle {
    private String licensePlate;
    private String color;
    private String model;

    public Vehicle(String licensePlate, String color, String model) {
        this.licensePlate = licensePlate;
        this.color = color;
        this.model = model;
    }

    /**
     * Returns the type of this vehicle
     */
    public abstract VehicleType getVehicleType();

    /**
     * Returns list of slot types this vehicle can park in
     */
    public abstract List<SlotType> getCompatibleSlotTypes();

    // Getters
    public String getLicensePlate() {
        return licensePlate;
    }

    public String getColor() {
        return color;
    }

    public String getModel() {
        return model;
    }

    // Setters
    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "licensePlate='" + licensePlate + '\'' +
                ", color='" + color + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
