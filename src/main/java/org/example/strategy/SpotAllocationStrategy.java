package org.example.strategy;

import org.example.domain.parkingFloor.Floor;
import org.example.domain.parkingSpot.ParkingSpot;
import org.example.domain.vehicle.Vehicle;

import java.util.List;

public interface SpotAllocationStrategy {
    ParkingSpot findSpot(Vehicle vehicle, List<Floor> floors);
}