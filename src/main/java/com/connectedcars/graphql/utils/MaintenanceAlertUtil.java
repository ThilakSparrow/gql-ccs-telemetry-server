package com.connectedcars.graphql.utils;

import com.connectedcars.graphql.model.maintenanceAlert.AlertType;

public class MaintenanceAlertUtil {

    public static String generateMaintenanceAlertId(final String vehicleId, final AlertType alertType) {
        return String.format("%s_%s", vehicleId, alertType.name());
    }

    public static String getAlertMessage(AlertType alertType, Double telemetryValue) {
        return switch (alertType) {
            case OIL_CHANGE ->
                    String.format("Oil change alert triggered. The oil level is low (value: %.2f).", telemetryValue);
            case TIRE_PRESSURE ->
                    String.format("Tire pressure alert triggered. The tire pressure is low (value: %.2f PSI).", telemetryValue);
            case LOW_FUEL ->
                    String.format("Low fuel alert triggered. The fuel level is low (value: %.2f).", telemetryValue);
            case LOW_BATTERY ->
                    String.format("Low battery alert triggered. The battery level is low (value: %.2f%%).", telemetryValue);
            default -> String.format("%s alert triggered with telemetry value: %.2f", alertType, telemetryValue);
        };
    }

}

