package com.connectedcars.graphql.resolver;

import com.connectedcars.graphql.aop.SecuredScope;
import com.connectedcars.graphql.model.maintenanceAlert.AlertStatus;
import com.connectedcars.graphql.model.maintenanceAlert.AlertType;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.service.serviceImpl.MaintenanceAlertServiceImpl;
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
public class MaintenanceAlertController {

    private final MaintenanceAlertServiceImpl maintenanceAlertService;

    @QueryMapping
    @SecuredScope(scope = Scope.READ)
    public List<MaintenanceAlert> getAlertsByVehicleId(@Argument String vehicleId) {
        return maintenanceAlertService.getAlertsByVehicleId(vehicleId);
    }

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public MaintenanceAlert updateAlertStatus(@Argument String maintenanceAlertId,@Argument AlertStatus status) {
        return maintenanceAlertService.updateAlertStatus(maintenanceAlertId, status);
    }

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public MaintenanceAlert notifySoftwareUpdateAvailable(@Argument String vehicleId, @Argument String message) {
        return maintenanceAlertService.notifySoftwareUpdateAvailable(vehicleId, message);
    }

}
