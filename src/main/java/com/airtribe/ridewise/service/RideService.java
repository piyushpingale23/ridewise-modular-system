package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.exception.RideNotFoundException;
import com.airtribe.ridewise.exception.RiderNotFoundException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.RideStatus;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.strategy.matching.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;

public class RideService {

    private final RideRepository rideRepository;
    private final RiderRepository riderRepository;
    private final DriverRepository driverRepository;

    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;

    public RideService(RideRepository rideRepository, RiderRepository riderRepository, DriverRepository driverRepository,
            RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {

        this.rideRepository = rideRepository;
        this.riderRepository = riderRepository;
        this.driverRepository = driverRepository;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Long riderId, double distance) {

        Rider rider = riderRepository.findById(riderId)
                .orElseThrow(() -> new RiderNotFoundException("Rider not found with id: " + riderId));

        List<Driver> availableDrivers = driverRepository.findAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            throw new NoDriverAvailableException("No driver available");
        }

        Driver driver = matchingStrategy.findDriver(rider, availableDrivers);
        if (driver == null) {
            throw new NoDriverAvailableException("No driver available");
        }

        driver.setAvailable(false);
        driverRepository.save(driver);

        Ride ride = Ride.builder()
                .id(IdGenerator.nextId())
                .rider(rider)
                .driver(driver)
                .distance(distance)
                .status(RideStatus.ASSIGNED)
                .build();

        return rideRepository.save(ride);
    }

    public FareReceipt generateFareReceipt(Long rideId) {
        Ride ride = getRideById(rideId);
        double amount = fareStrategy.calculateFare(ride);
        return FareReceipt.builder()
                .rideId(rideId)
                .amount(amount)
                .generatedAt(LocalDateTime.now())
                .build();
    }

    public void completeRide(Long rideId) {

        Ride ride = getRideById(rideId);
        if (ride.getStatus() == RideStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled ride cannot be completed");
        }

        ride.setStatus(RideStatus.COMPLETED);

        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driver.setCompletedRides(
                driver.getCompletedRides() + 1);

        driverRepository.save(driver);
        rideRepository.save(ride);
    }

    public void cancelRideByRider(Long rideId) {

        Ride ride = getRideById(rideId);
        if (ride.getStatus() == RideStatus.COMPLETED) {
            throw new IllegalStateException("Completed ride cannot be cancelled");
        }

        ride.setStatus(RideStatus.CANCELLED);

        Driver driver = ride.getDriver();
        driver.setAvailable(true);

        driverRepository.save(driver);
        rideRepository.save(ride);
    }

    public Ride getRideById(Long rideId) {

        return rideRepository.findById(rideId)
                .orElseThrow(() -> new RideNotFoundException("Ride not found with id: " + rideId));
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}