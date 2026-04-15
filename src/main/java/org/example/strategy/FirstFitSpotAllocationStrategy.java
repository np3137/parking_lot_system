package org.example.strategy;

import org.example.domain.parkingFloor.Floor;
import org.example.domain.parkingSpot.ParkingSpot;
import org.example.domain.vehicle.Vehicle;

import java.util.List;

public class FirstFitSpotAllocationStrategy implements SpotAllocationStrategy {
    @Override
    public ParkingSpot findSpot(Vehicle vehicle, List<Floor> floors) {
        for (Floor floor : floors) {
            for (ParkingSpot spot : floor.getSpots().values()) {
                if (spot.isAvailable() && spot.canHost(vehicle)) {
                    return spot;
                }
            }
        }
        return null;
    }
}