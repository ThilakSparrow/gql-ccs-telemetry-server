package com.connectedcars.graphql.service.serviceImpl;

import com.connectedcars.graphql.exception.execptions.DataNotFoundException;
import com.connectedcars.graphql.input.VehicleTelemetryInput;
import com.connectedcars.graphql.model.maintenanceAlert.AlertType;
import com.connectedcars.graphql.model.vehicleTelemetry.Location;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import com.connectedcars.graphql.repository.VehicleTelemetryRepository;
import com.connectedcars.graphql.service.VehicleTelemetryService;
import com.connectedcars.graphql.service.subscription.SubscriptionService;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

import static com.connectedcars.graphql.utils.VehicleTelemetryUtils.*;
import static com.connectedcars.graphql.utils.VehicleUtils.validateVehicleId;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleTelemetryServiceImpl implements VehicleTelemetryService {

    private static final Log logger = LogFactory.getLog(VehicleTelemetryServiceImpl.class);

    private final VehicleTelemetryRepository vehicleTelemetryRepository;
    private final SubscriptionService subscriptionService;
    private final MaintenanceAlertServiceImpl maintenanceAlertService;
    private final VehicleServiceImpl vehicleService;

    private static final Double LOW_FUEL_THRESHOLD = 5.0;
    private static final Double LOW_BATTERY_THRESHOLD = 20.0; // in percentage
    private static final Double TIRE_PRESSURE_THRESHOLD = 25.0; // in PSI
    private static final Double OIL_CHANGE_THRESHOLD = 5000.0; // in kilometers


    @Override
    public VehicleTelemetry addVehicleTelemetry(@NotNull final VehicleTelemetryInput input) {
        validateInput(input);
        checkAndCreateAlert(input);
        final VehicleTelemetry vehicleTelemetry = createVehicleTelemetryObject(input);
        subscriptionService.publishTelemetry(vehicleTelemetry);
        return vehicleTelemetryRepository.save(vehicleTelemetry);
    }

    private VehicleTelemetry createVehicleTelemetryObject(final VehicleTelemetryInput input){
        return VehicleTelemetry.builder()
                .vehicle(vehicleService.fetchVehicleByVehicleId(input.vehicleId()))
                .timestamp(OffsetDateTime.now())
                .speed(input.speed())
                .location(new Location(
                        input.locationInput().latitude(),
                        input.locationInput().longitude())
                )
                .fuelLevel(input.fuelLevel())
                .build();
    }

    private void checkAndCreateAlert(final VehicleTelemetryInput input) {
        final String vehicleId = input.vehicleId();
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.fuelLevel(), LOW_FUEL_THRESHOLD, AlertType.LOW_FUEL);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.batteryLevel(), LOW_BATTERY_THRESHOLD, AlertType.LOW_BATTERY);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.tirePressure(), TIRE_PRESSURE_THRESHOLD, AlertType.TIRE_PRESSURE);
        checkAndCreateAlertIfThresholdExceeded(vehicleId, input.oilLevel(), OIL_CHANGE_THRESHOLD, AlertType.OIL_CHANGE);
    }

    private void checkAndCreateAlertIfThresholdExceeded(final String vehicleId,final Double telemetryValue,final Double threshold,final AlertType alertType) {
        if (telemetryValue != null && telemetryValue < threshold) {
            maintenanceAlertService.createMaintenanceAlert(vehicleId, alertType);
        }
    }

    @Override
    public List<VehicleTelemetry> getAllTelemetryData() {
        return vehicleTelemetryRepository.findAll();
    }

    @Override
    @Transactional
    public String deleteTelemetryData(final String vehicleId) {
        validateVehicleId(vehicleId);
        getTelemetryListOrThrow(vehicleId);
        vehicleTelemetryRepository.deleteAllByVehicleId(vehicleId);
        return String.format("Vehicle telemetry data for vehicle ID '%s' was deleted successfully.", vehicleId);
    }

    @Override
    public List<VehicleTelemetry> getAllVehicleTelemetryDataForId(final String vehicleId) {
        validateVehicleId(vehicleId);
        return getTelemetryListOrThrow(vehicleId);
    }

    private List<VehicleTelemetry> getTelemetryListOrThrow(final String vehicleId) {
        final List<VehicleTelemetry> telemetryList = vehicleTelemetryRepository.findAllByVehicleId(vehicleId);
        if (telemetryList.isEmpty()) {
            throw new DataNotFoundException(
                    String.format("No telemetry data found for vehicle ID: %s", vehicleId),
                    HttpStatus.NOT_FOUND.value()
            );
        }
        return telemetryList;
    }

}
