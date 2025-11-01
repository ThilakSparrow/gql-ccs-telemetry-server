package com.connectedcars.graphql.service;

import com.connectedcars.graphql.model.maintenanceAlert.AlertStatus;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MaintenanceAlertService {
    List<MaintenanceAlert> getAlertsByVehicleId(String vehicleId);
    MaintenanceAlert updateAlertStatus(String maintenanceAlert, AlertStatus status);
}
