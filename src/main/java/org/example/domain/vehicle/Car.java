package org.example.domain.vehicle;

import org.example.common.SpotType;
import org.example.common.VehicleType;

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR);
    }

    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.COMPACT;
    }
}