package com.connectedcars.graphql.service;

import com.connectedcars.graphql.input.VehicleTelemetryInput;
import com.connectedcars.graphql.model.maintenanceAlert.AlertType;
import com.connectedcars.graphql.service.serviceImpl.MaintenanceAlertServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.connectedcars.graphql.utils.MaintenanceAlertUtil.getAlertMessage;

@Service
@RequiredArgsConstructor
public class AlertEvaluationService {

    private final MaintenanceAlertServiceImpl maintenanceAlertService;

    private static final Double LOW_FUEL_THRESHOLD = 5.0;
    private static final Double LOW_BATTERY_THRESHOLD = 20.0; // in percentage
    private static final Double TIRE_PRESSURE_THRESHOLD = 25.0; // in PSI
    private static final Double OIL_CHANGE_THRESHOLD = 5000.0; // in kilometers

    public void checkAndCreateAlert(final VehicleTelemetryInput input) {
        final String vehicleId = input.vehicleId();
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.fuelLevel(), LOW_FUEL_THRESHOLD, AlertType.LOW_FUEL);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.batteryLevel(), LOW_BATTERY_THRESHOLD, AlertType.LOW_BATTERY);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.tirePressure(), TIRE_PRESSURE_THRESHOLD, AlertType.TIRE_PRESSURE);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.oilLevel(), OIL_CHANGE_THRESHOLD, AlertType.OIL_CHANGE);
    }

    private void checkAndCreateAlertIfThresholdExceeded(final String vehicleId,final Double telemetryValue,final Double threshold,final AlertType alertType) {
        if (telemetryValue != null && telemetryValue < threshold) {
            final String message = getAlertMessage(alertType, threshold);
            maintenanceAlertService.createMaintenanceAlert(vehicleId, alertType, message);
        }
    }

}
