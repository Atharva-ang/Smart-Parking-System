package com.smartParking.parking_system.service;

import com.smartParking.parking_system.model.*;
import com.smartParking.parking_system.repository.ParkingSpotRepository;
import com.smartParking.parking_system.strategy.FeeStrategy;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ParkingServiceImpl implements ParkingService {

    private final ParkingSpotRepository repository;
    private final Map<VehicleType, FeeStrategy> feeStrategies;


    public ParkingServiceImpl(ParkingSpotRepository repository, List<FeeStrategy> strategies) {
        this.repository = repository;

        this.feeStrategies = strategies.stream()
                .collect(Collectors.toMap(FeeStrategy::getVehicleType, Function.identity()));
    }

    @Override
    public synchronized Ticket issueTicket(Vehicle vehicle) {

        Optional<ParkingSpot> spotOptional = repository.findAvailableSpot(vehicle.getType());

        if (spotOptional.isEmpty()) {
            throw new RuntimeException("Parking Lot Full");
        }

        ParkingSpot spot = spotOptional.get();


        spot.park(vehicle);

        return new Ticket(vehicle, spot);
    }
    @Override
    public double processExit(Ticket ticket) {

        long hours = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours();


        FeeStrategy strategy = feeStrategies.get(ticket.getVehicle().getType());


        double fee = strategy.calculateFee(hours);


        ticket.getSpot().unpark();

        return fee;
    }
    @Override
    public Map<VehicleType, Long> getAvailability() {
        return repository.findAll().stream()
                .filter(spot -> !spot.isOccupied())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotType, Collectors.counting()));
    }
}