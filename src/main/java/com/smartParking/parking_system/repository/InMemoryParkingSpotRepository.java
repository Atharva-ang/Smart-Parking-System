package com.smartParking.parking_system.repository;

import com.smartParking.parking_system.model.ParkingSpot;
import com.smartParking.parking_system.model.VehicleType;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemoryParkingSpotRepository implements ParkingSpotRepository {

    private final List<ParkingSpot> spots = new ArrayList<>();

    @Override
    public void save(ParkingSpot spot) {
        spots.add(spot);
    }

    @Override
    public List<ParkingSpot> findAll() {
        return new ArrayList<>(spots);
    }

    @Override
    public List<ParkingSpot> findByType(VehicleType type) {
        return spots.stream()
                .filter(spot -> spot.getSpotType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ParkingSpot> findAvailableSpot(VehicleType type) {
        return spots.stream()
                .filter(spot -> spot.getSpotType() == type && !spot.isOccupied())
                .findFirst();
    }
}