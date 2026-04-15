package org.example.domain.parkingSpot;

import org.example.common.SpotType;
import org.example.common.VehicleType;
import org.example.domain.vehicle.Vehicle;

public class CompactSpot extends ParkingSpot {
    public CompactSpot(String spotId) {
        super(spotId, SpotType.COMPACT);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.CAR;
    }
}