package com.connectedcars.graphql.resolver;

import com.connectedcars.graphql.aop.SecuredScope;
import com.connectedcars.graphql.input.VehicleTelemetryInput;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import com.connectedcars.graphql.service.subscription.SubscriptionService;
import com.connectedcars.graphql.service.serviceImpl.VehicleTelemetryServiceImpl;
import com.connectedcars.graphql.utils.Scope;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import reactor.core.publisher.Flux;

import java.util.List;

@Controller
@CrossOrigin
@RequiredArgsConstructor
public class VehicleTelemetryController {

    private final VehicleTelemetryServiceImpl vehicleTelemetryService;
    private final SubscriptionService subscriptionService;

    @QueryMapping(value = "getAllVehicleTelemetryData")
    @SecuredScope(scope = Scope.READ)
    public List<VehicleTelemetry> getAllVehicleTelemetryData(){
        return vehicleTelemetryService.getAllTelemetryData();
    }

    @QueryMapping(value = "getTelemetryDataForVehicleId")
    @SecuredScope(scope = Scope.READ)
    public List<VehicleTelemetry> getListOfVehicleTelemetryDataForVehicleId(@Argument String vehicleId){
        return vehicleTelemetryService.getAllVehicleTelemetryDataForId(vehicleId);
    }

    @MutationMapping(value = "addTelemetryData")
    @SecuredScope(scope = Scope.WRITE)
    public VehicleTelemetry addVehicleTelemetryData(@Argument VehicleTelemetryInput vehicleTelemetryInput){
        return vehicleTelemetryService.addVehicleTelemetry(vehicleTelemetryInput);
    }

    @MutationMapping(value = "deleteTelemetryDataForVehicleId")
    @SecuredScope(scope = Scope.WRITE)
    public String deleteVehicleTelemetryData(@Argument String vehicleId){
        return vehicleTelemetryService.deleteTelemetryData(vehicleId);
    }

    @SubscriptionMapping("liveTelemetryUpdateFor")
    public Flux<VehicleTelemetry> liveVehicleTelemetryUpdate(@Argument String vehicleId){
        return subscriptionService.subscribeToTelemetry(vehicleId);
    }

    @SubscriptionMapping("liveMaintenanceAlertFor")
    public Flux<MaintenanceAlert> subscribeToAlerts(@Argument String vehicleId) {
        return subscriptionService.subscribeToAlert(vehicleId);
    }

}
