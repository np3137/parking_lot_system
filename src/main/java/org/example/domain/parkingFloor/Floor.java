package org.example.domain.parkingFloor;

import org.example.domain.parkingSpot.ParkingSpot;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Floor {
    private final int floorNum;
    private final Map<String, ParkingSpot> spotMap;

    public Floor(int floorNum) {
        this.floorNum = floorNum;
        this.spotMap = new HashMap<>();
    }

    public int getFloorNum() {
        return floorNum;
    }

    public void addSpot(ParkingSpot spot) {
        spotMap.put(spot.getSpotId(), spot);
    }

    public ParkingSpot getSpot(String spotId) {
        return spotMap.get(spotId);
    }

    public Map<String, ParkingSpot> getSpots() {
        return Collections.unmodifiableMap(spotMap);
    }
}