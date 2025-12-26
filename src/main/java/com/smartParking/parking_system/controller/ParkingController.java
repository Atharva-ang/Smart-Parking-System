package com.smartParking.parking_system.controller;

import com.smartParking.parking_system.model.Car;
import com.smartParking.parking_system.model.Ticket;
import com.smartParking.parking_system.model.VehicleType;
import com.smartParking.parking_system.service.ParkingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }


    @GetMapping("/enter/{licensePlate}")
    public Ticket enterLot(@PathVariable String licensePlate) {

        return parkingService.issueTicket(new Car(licensePlate));
    }


    @PostMapping("/exit")
    public String exitLot(@RequestBody Ticket ticket) {
        double fee = parkingService.processExit(ticket);
        return "Vehicle " + ticket.getVehicle().getLicensePlate() + " exited. Total Fee: $" + fee;
    }
    @GetMapping("/availability")
    public Map<VehicleType, Long> getAvailability() {
        return parkingService.getAvailability();
    }
}