package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.util.IdGenerator;
import java.util.List;

public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver registerDriver(String name, String location) {

        Driver driver = new Driver(IdGenerator.nextId(), name, location, true, 0);
        return driverRepository.save(driver);
    }

    public Driver getDriverById(Long driverId) {

        return driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + driverId));
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findAvailableDrivers();
    }

    public void updateAvailability(Long driverId, boolean available) {

        Driver driver = getDriverById(driverId);
        driver.setAvailable(available);
        driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
}