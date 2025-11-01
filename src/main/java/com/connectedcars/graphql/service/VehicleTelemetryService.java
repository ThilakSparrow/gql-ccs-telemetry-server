package com.connectedcars.graphql.service;

import com.connectedcars.graphql.input.VehicleTelemetryInput;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VehicleTelemetryService {
    VehicleTelemetry addVehicleTelemetry(@NotNull VehicleTelemetryInput input);
    List<VehicleTelemetry> getAllTelemetryData();
    String deleteTelemetryData(String vehicleId);
    List<VehicleTelemetry> getAllVehicleTelemetryDataForId(@NotNull String vehicleId);
}
