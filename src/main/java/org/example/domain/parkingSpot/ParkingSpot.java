package org.example.domain.parkingSpot;

import org.example.common.SpotStatus;
import org.example.common.SpotType;
import org.example.domain.vehicle.Vehicle;

import java.util.concurrent.locks.ReentrantLock;

public abstract class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private SpotStatus spotStatus;
    private String ticketId;
    private Vehicle parkedVehicle;
    private final ReentrantLock lock;

    protected ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.spotStatus = SpotStatus.AVAILABLE;
        this.lock = new ReentrantLock();
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getType() {
        return spotType;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isAvailable() {
        return spotStatus == SpotStatus.AVAILABLE;
    }

    public boolean assign(Vehicle vehicle, String ticketId) {
        lock.lock();
        try
        {
            if (spotStatus != SpotStatus.AVAILABLE) {
                return false;
            }
            if (!canFitVehicle(vehicle)) {
                return false;
            }
            this.ticketId = ticketId;
            this.parkedVehicle = vehicle;
            this.spotStatus = SpotStatus.OCCUPIED;
            return true;
        }
        finally
        {
            lock.unlock();
        }
    }

    public void free() {
        lock.lock();
        try {
            this.ticketId = null;
            this.parkedVehicle = null;
            this.spotStatus = SpotStatus.AVAILABLE;
        } finally {
            lock.unlock();
        }
    }

    public boolean canHost(Vehicle vehicle) {
        return isAvailable() && canFitVehicle(vehicle);
    }

    protected abstract boolean canFitVehicle(Vehicle vehicle);
}