package org.example.domain.parkingSpot;

import org.example.common.SpotType;
import org.example.common.VehicleType;
import org.example.domain.vehicle.Vehicle;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(String spotId) {
        super(spotId, SpotType.BIKE);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.BIKE;
    }
}