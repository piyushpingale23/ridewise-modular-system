package com.airtribe.ridewise.strategy.matching;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(
            Rider rider,
            List<Driver> availableDrivers) {

        return availableDrivers.stream()
                .findFirst()
                .orElse(null);
    }
}