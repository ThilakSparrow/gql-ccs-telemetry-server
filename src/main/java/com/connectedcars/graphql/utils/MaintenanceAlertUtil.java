package com.connectedcars.graphql.utils;

import com.connectedcars.graphql.model.maintenanceAlert.AlertType;

public class MaintenanceAlertUtil {

    public static String generateMaintenanceAlertId(final String vehicleId, final AlertType alertType) {
        return String.format("%s_%s", vehicleId, alertType.name());
    }
}

