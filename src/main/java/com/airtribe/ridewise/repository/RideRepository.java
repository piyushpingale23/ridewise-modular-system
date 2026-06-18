package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Ride;
import java.util.*;

public class RideRepository {

    private final Map<Long, Ride> rides = new HashMap<>();

    public Ride save(Ride ride) {
        rides.put(ride.getId(), ride);
        return ride;
    }

    public Optional<Ride> findById(Long id) {
        return Optional.ofNullable(rides.get(id));
    }

    public List<Ride> findAll() {
        return new ArrayList<>(rides.values());
    }
}