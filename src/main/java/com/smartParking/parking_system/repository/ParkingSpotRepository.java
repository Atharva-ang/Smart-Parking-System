package com.smartParking.parking_system.repository;

import com.smartParking.parking_system.model.ParkingSpot;
import com.smartParking.parking_system.model.VehicleType;
import java.util.List;
import java.util.Optional;


public interface ParkingSpotRepository {
    List<ParkingSpot> findAll();
    List<ParkingSpot> findByType(VehicleType type);
    Optional<ParkingSpot> findAvailableSpot(VehicleType type);
    void save(ParkingSpot spot);
}