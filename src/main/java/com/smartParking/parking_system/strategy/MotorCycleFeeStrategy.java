package com.smartParking.parking_system.strategy;

import com.smartParking.parking_system.model.VehicleType;
import org.springframework.stereotype.Component;

@Component
public class MotorCycleFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(long hours) {
        
        long billableHours = Math.max(1, hours);
        return billableHours * 10.0;
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.MOTORCYCLE;
    }
}