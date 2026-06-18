package com.airtribe.ridewise.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Driver {

    private Long id;
    private String name;
    private String currentLocation;
    private boolean available;
    private int completedRides;
}