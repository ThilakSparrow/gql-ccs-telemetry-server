package com.connectedcars.graphql.service;

import com.connectedcars.graphql.input.VehicleInput;
import com.connectedcars.graphql.model.vehicle.Vehicle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VehicleService {
     Vehicle addVehicle(VehicleInput vehicleInput);
     Vehicle updateVehicle(VehicleInput vehicleInput);
     List<Vehicle> getAllVehicles();
     Vehicle getVehicleById(String vehicleId);
     String deleteVehicle(String vehicleId);
}