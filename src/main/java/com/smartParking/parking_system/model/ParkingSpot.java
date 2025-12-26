package com.smartParking.parking_system.model;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ParkingSpot {
    private final String spotId;
    private final VehicleType spotType;
    private final int floor;
    private boolean isOccupied;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleType spotType, int floor) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.floor = floor;
        this.isOccupied = false;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        return !isOccupied && this.spotType == vehicle.getType();
    }

    public void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public void unpark() {
        this.parkedVehicle = null;
        this.isOccupied = false;
    }
}