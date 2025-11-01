package com.connectedcars.graphql.input;

import java.time.OffsetDateTime;

public record VehicleInput (String vehicleId,
                            String brand,
                            String model,
                            String variant,
                            String engineType,
                            String fuelType,
                            Integer year,
                            Double currentMileage,
                            OffsetDateTime lastServiceDate,
                            Double lastServiceMileage){}
