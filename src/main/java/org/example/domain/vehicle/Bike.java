package org.example.domain.vehicle;

import org.example.common.SpotType;
import org.example.common.VehicleType;

public class Bike extends Vehicle {
    public Bike(String licensePlate) {
        super(licensePlate, VehicleType.BIKE);
    }

    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.BIKE;
    }
}