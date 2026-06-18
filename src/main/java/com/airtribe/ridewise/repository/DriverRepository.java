package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Driver;
import java.util.*;
import java.util.stream.Collectors;

public class DriverRepository {

    private final Map<Long, Driver> drivers = new HashMap<>();

    public Driver save(Driver driver) {
        drivers.put(driver.getId(), driver);
        return driver;
    }

    public Optional<Driver> findById(Long id) {
        return Optional.ofNullable(drivers.get(id));
    }

    public List<Driver> findAll() {
        return new ArrayList<>(drivers.values());
    }

    public List<Driver> findAvailableDrivers() {

        return drivers.values()
                .stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }
}