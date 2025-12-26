package com.smartParking.parking_system.config;

import com.smartParking.parking_system.model.ParkingSpot;
import com.smartParking.parking_system.model.VehicleType;
import com.smartParking.parking_system.repository.ParkingSpotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ParkingSpotRepository parkingSpotRepository) {
        return args -> {
            // Floor 1: Motorcycle Haven
            for (int i = 1; i <= 10; i++) {
                parkingSpotRepository.save(new ParkingSpot("M-" + i, VehicleType.MOTORCYCLE, 1));
            }

            // Floor 2: Car Paradise
            for (int i = 1; i <= 10; i++) {
                parkingSpotRepository.save(new ParkingSpot("C-" + i, VehicleType.CAR, 2));
            }

            // Floor 3: Heavy Duty (Buses)
            for (int i = 1; i <= 5; i++) {
                parkingSpotRepository.save(new ParkingSpot("B-" + i, VehicleType.BUS, 3));
            }
        };
    }
}