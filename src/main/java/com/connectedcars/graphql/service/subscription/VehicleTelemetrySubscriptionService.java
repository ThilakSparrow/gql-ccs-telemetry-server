package com.connectedcars.graphql.service.subscription;

import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class VehicleTelemetrySubscriptionService {

    private final Map<String, Sinks.Many<VehicleTelemetry>> telemetrySubscribers = new ConcurrentHashMap<>();
    private final Map<String, Sinks.Many<MaintenanceAlert>> alertSubscribers = new ConcurrentHashMap<>();

    public Flux<VehicleTelemetry> subscribeToTelemetry(final String vehicleId) {
        log.debug("Subscribing to telemetry updates for vehicle ID: {}", vehicleId);
        final Sinks.Many<VehicleTelemetry> sink = Sinks.many().multicast().directBestEffort();
        telemetrySubscribers.put(vehicleId, sink);
        log.debug("Vehicle Telemetry Subscription for vehicle ID: {} added successfully", vehicleId);
        return sink.asFlux();
    }

    public Flux<MaintenanceAlert> subscribeToAlert(final String vehicleId){
        final Sinks.Many<MaintenanceAlert> sink = Sinks.many().multicast().directBestEffort();
        alertSubscribers.put(vehicleId, sink);
        log.debug("Maintenance Alert Subscription for vehicle ID: {} added successfully", vehicleId);
        return sink.asFlux();
    }


    public void publishTelemetry(final VehicleTelemetry vehicleTelemetry) {
        log.debug("Publishing telemetry data for vehicle ID: {}", vehicleTelemetry.getVehicle().getVehicleId());
        final Sinks.Many<VehicleTelemetry> sink = telemetrySubscribers.get(vehicleTelemetry.getVehicle().getVehicleId());
        if (sink != null) {
            log.debug("Sink found for vehicle ID: {}, publishing data", vehicleTelemetry.getVehicle().getVehicleId());
            sink.tryEmitNext(vehicleTelemetry);
            log.info("Published telemetry data for vehicle ID: {}", vehicleTelemetry.getVehicle().getVehicleId());
        }
    }

    public void publishAlert(MaintenanceAlert maintenanceAlert){
        log.debug("Publishing Maintenance alert for vehicle ID: {}", maintenanceAlert.getVehicle().getVehicleId());
        final Sinks.Many<MaintenanceAlert> sink = alertSubscribers.get(maintenanceAlert.getVehicle().getVehicleId());
        if(sink != null){
            log.debug("Sink found for vehicle ID: {}, publishing maintenance alert", maintenanceAlert.getVehicle().getVehicleId());
            sink.tryEmitNext(maintenanceAlert);
            log.info("Published maintenance alert data for vehicle ID: {}", maintenanceAlert.getVehicle().getVehicleId());
        }
    }
}
