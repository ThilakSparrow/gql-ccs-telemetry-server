package com.connectedcars.graphql.resolver;

import com.connectedcars.graphql.aop.SecuredScope;
import com.connectedcars.graphql.input.VehicleInput;
import com.connectedcars.graphql.model.vehicle.Vehicle;
import com.connectedcars.graphql.service.serviceImpl.VehicleServiceImpl;
import com.connectedcars.graphql.utils.Scope;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@Controller
@CrossOrigin
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleServiceImpl vehicleService;

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public Vehicle addVehicle(@Argument VehicleInput vehicleInput) {
        return vehicleService.addVehicle(vehicleInput);
    }

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public Vehicle updateVehicle(@Argument VehicleInput vehicleInput) {
        return vehicleService.updateVehicle(vehicleInput);
    }

    @QueryMapping
    @SecuredScope(scope = Scope.READ)
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @QueryMapping
    @SecuredScope(scope = Scope.READ)
    public Vehicle getVehicleById(@Argument String vehicleId) {
        return vehicleService.getVehicleById(vehicleId);
    }

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public String deleteVehicle(@Argument String vehicleId) {
        return vehicleService.deleteVehicle(vehicleId);
    }
}
