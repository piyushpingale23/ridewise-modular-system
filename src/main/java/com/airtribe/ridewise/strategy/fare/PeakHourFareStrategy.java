package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy
        implements FareStrategy {

    private static final double RATE_PER_KM = 15.0;

    @Override
    public double calculateFare(Ride ride) {

        return ride.getDistance() * RATE_PER_KM;
    }
}