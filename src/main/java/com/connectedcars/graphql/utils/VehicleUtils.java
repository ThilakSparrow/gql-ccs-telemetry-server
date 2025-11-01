package com.connectedcars.graphql.utils;

import com.connectedcars.graphql.input.VehicleInput;

public class VehicleUtils {

    public static void validateVehicleInputData(final VehicleInput vehicleInput) {
        if (vehicleInput == null)
            throw new IllegalArgumentException("VehicleInput cannot be null");
        validateVehicleId(vehicleInput.vehicleId());
        if (vehicleInput.brand() == null || vehicleInput.brand().isEmpty())
            throw new IllegalArgumentException("Brand cannot be null or empty");
        if (vehicleInput.model() == null || vehicleInput.model().isEmpty())
            throw new IllegalArgumentException("Model cannot be null or empty");
    }

    public static void validateVehicleId(String vehicleId){
        if (vehicleId == null || vehicleId.isEmpty())
            throw new IllegalArgumentException("Vehicle ID cannot be null or empty");
    }

}
