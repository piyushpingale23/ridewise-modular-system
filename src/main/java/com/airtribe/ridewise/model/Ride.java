package com.airtribe.ridewise.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Ride {

    private Long id;
    private Rider rider;
    private Driver driver;
    private double distance;
    private RideStatus status;
}