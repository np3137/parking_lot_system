package org.example.domain.parkingSpot;

import org.example.common.SpotType;
import org.example.common.VehicleType;
import org.example.domain.vehicle.Vehicle;

public class LargeSpot extends ParkingSpot {
    public LargeSpot(String spotId) {
        super(spotId, SpotType.LARGE);
    }

    @Override
    protected boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.TRUCK;
    }
}