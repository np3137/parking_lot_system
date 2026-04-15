package org.example.strategy.pricing;

import org.example.common.VehicleType;

public interface PricingStrategy {
    double calculate(long hours, VehicleType vehicleType);
}
