package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Rider;
import java.util.*;

public class RiderRepository {

    private final Map<Long, Rider> riders = new HashMap<>();

    public Rider save(Rider rider) {
        riders.put(rider.getId(), rider);
        return rider;
    }

    public Optional<Rider> findById(Long id) {
        return Optional.ofNullable(riders.get(id));
    }

    public List<Rider> findAll() {
        return new ArrayList<>(riders.values());
    }
}