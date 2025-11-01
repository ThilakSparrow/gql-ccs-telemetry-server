package com.connectedcars.graphql.utils;

import com.connectedcars.graphql.exception.execptions.InvalidInputException;
import com.connectedcars.graphql.input.VehicleTelemetryInput;

public class VehicleTelemetryUtils {

    public static void validateInput(final VehicleTelemetryInput input) {
        if (input.speed() < 0)
            throw new InvalidInputException("Speed cannot be negative. Valid speed range is 0 or greater.");
        if (!isValidLatitude(input.locationInput().latitude()))
            throw new InvalidInputException("Invalid latitude value. Valid latitude range is between -90 and 90 degrees.");
        if (!isValidLongitude(input.locationInput().longitude()))
            throw new InvalidInputException("Invalid longitude value. Valid longitude range is between -180 and 180 degrees.");
        if (input.fuelLevel() < 0 || input.fuelLevel() > 100)
            throw new InvalidInputException("Invalid fuel level. Valid fuel level range is between 0 and 100 percent.");
    }

    public static boolean isValidLatitude(final double latitude) {
        return latitude >= -90 && latitude <= 90;
    }

    public static boolean isValidLongitude(final double longitude) {
        return longitude >= -180 && longitude <= 180;
    }

}
