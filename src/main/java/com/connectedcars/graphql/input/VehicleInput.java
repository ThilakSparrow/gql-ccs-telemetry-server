package com.connectedcars.graphql.input;

public record VehicleInput (String vehicleId,
    String brand,
    String model,
    String variant,
    String engineType,
    String fuelType,
    Integer year){}
