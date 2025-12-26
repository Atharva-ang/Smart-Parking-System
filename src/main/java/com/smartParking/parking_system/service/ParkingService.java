package com.smartParking.parking_system.service;

import com.smartParking.parking_system.model.Ticket;
import com.smartParking.parking_system.model.Vehicle;
import com.smartParking.parking_system.model.VehicleType;

import java.util.Map;


public interface ParkingService {
    Ticket issueTicket(Vehicle vehicle);
    double processExit(Ticket ticketId);
    Map<VehicleType, Long> getAvailability();
}