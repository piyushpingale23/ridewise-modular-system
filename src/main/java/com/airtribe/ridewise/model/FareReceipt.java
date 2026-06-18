package com.airtribe.ridewise.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class FareReceipt {

    private Long rideId;
    private double amount;
    private LocalDateTime generatedAt;

}