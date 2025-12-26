package com.smartParking.parking_system.strategy;

import com.smartParking.parking_system.model.VehicleType;


public interface FeeStrategy {
    double calculateFee(long hours);
    VehicleType getVehicleType();
}