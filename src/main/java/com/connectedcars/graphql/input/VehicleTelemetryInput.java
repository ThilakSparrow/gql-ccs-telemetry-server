package com.connectedcars.graphql.input;

public record VehicleTelemetryInput(
    String vehicleId,
    LocationInput locationInput,
    Double speed,
    Double fuelLevel,
    Double batteryLevel,
    Double tirePressure,
    Double mileage,
    Double engineTemperature,
    Double oilLevel,
    Boolean checkEngineLight){}

