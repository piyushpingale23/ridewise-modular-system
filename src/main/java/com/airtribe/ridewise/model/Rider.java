package com.airtribe.ridewise.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Rider {

    private Long id;
    private String name;
    private String location;
}