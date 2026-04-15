package org.example.strategy.pricing.impl;

import org.example.common.VehicleType;
import org.example.strategy.pricing.PricingStrategy;

import java.util.HashMap;
import java.util.Map;

public class HourlyPricingStrategy implements PricingStrategy {

    private Map<VehicleType, Double> rates;

    public HourlyPricingStrategy() {
        rates = new HashMap<>();
        rates.put(VehicleType.CAR, 10.0);
        rates.put(VehicleType.BIKE, 5.0);
        rates.put(VehicleType.TRUCK, 20.0);
    }

    @Override
    public double calculate(long hours, VehicleType vehicleType) {
        return rates.get(vehicleType) * hours;
    }
}
