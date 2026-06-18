package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.RiderNotFoundException;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.util.IdGenerator;
import java.util.List;

public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public Rider registerRider(String name, String location) {
        Rider rider = new Rider(IdGenerator.nextId(), name, location);
        return riderRepository.save(rider);
    }

    public Rider getRiderById(Long riderId) {

        return riderRepository.findById(riderId)
                .orElseThrow(() -> new RiderNotFoundException("Rider not found with id: " + riderId));
    }

    public List<Rider> getAllRiders() {
        return riderRepository.findAll();
    }
}