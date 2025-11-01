package com.connectedcars.graphql.service.serviceImpl;

import com.connectedcars.graphql.exception.execptions.DataNotFoundException;
import com.connectedcars.graphql.exception.execptions.DuplicateEntryException;
import com.connectedcars.graphql.model.maintenanceAlert.AlertStatus;
import com.connectedcars.graphql.model.maintenanceAlert.AlertType;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.repository.MaintenanceAlertRepository;
import com.connectedcars.graphql.service.MaintenanceAlertService;
import com.connectedcars.graphql.service.subscription.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static com.connectedcars.graphql.utils.MaintenanceAlertUtil.*;

@Service
@RequiredArgsConstructor
public class MaintenanceAlertServiceImpl implements MaintenanceAlertService {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceAlertServiceImpl.class);

    private final MaintenanceAlertRepository maintenanceAlertRepository;
    private final SubscriptionService subscriptionService;
    private final VehicleServiceImpl vehicleService;

    private static final String EXISTING_ALERT_MESSAGE = "A maintenance alert with ID '%s' already exists. Please review the existing alert or update its status.";
    private static final String MAINTENANCE_ALERT_NOT_FOUND = "No maintenance alert found with ID '%s'.";

    @Override
    public MaintenanceAlert createMaintenanceAlert(final String vehicleId, final AlertType alertType,final String message) {
        final String maintenanceAlertId = generateMaintenanceAlertId(vehicleId, alertType);
        checkForExistingAlert(maintenanceAlertId);
        final MaintenanceAlert newAlert = createMaintenanceAlertObject(vehicleId, alertType, maintenanceAlertId, message);
        final MaintenanceAlert savedAlert = maintenanceAlertRepository.save(newAlert);
        log.info("{} alert created for vehicle ID - '{}' ", alertType, vehicleId);
        subscriptionService.publishAlert(savedAlert);
        return savedAlert;
    }

    private MaintenanceAlert createMaintenanceAlertObject(
            final String vehicleId,
            final AlertType alertType,
            final String maintenanceAlertId,
            final String message) {
        return MaintenanceAlert.builder()
                .vehicle(vehicleService.fetchVehicleByVehicleId(vehicleId))
                .maintenanceAlertId(maintenanceAlertId)
                .message(message)
                .alertType(alertType)
                .alertStatus(AlertStatus.PENDING)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();
    }

    private Optional<MaintenanceAlert> fetchMaintenanceAlert(final String maintenanceAlertId) {
        return maintenanceAlertRepository.findByMaintenanceAlertId(maintenanceAlertId);
    }

    private void checkForExistingAlert(final String maintenanceAlertId) {
        final Optional<MaintenanceAlert> existingMaintenanceAlert = fetchMaintenanceAlert(maintenanceAlertId);
        if (existingMaintenanceAlert.isPresent()) {
            throw new DuplicateEntryException(
                    String.format(EXISTING_ALERT_MESSAGE, maintenanceAlertId),
                    HttpStatus.CONFLICT.value());
        }
    }

    private MaintenanceAlert getAlertOrThrow(final String maintenanceAlertId) {
        return fetchMaintenanceAlert(maintenanceAlertId)
                .orElseThrow(() -> new DataNotFoundException(
                        String.format(MAINTENANCE_ALERT_NOT_FOUND, maintenanceAlertId),
                        HttpStatus.NOT_FOUND.value()));
    }

    @Override
    public List<MaintenanceAlert> getAlertsByVehicleId(final String vehicleId) {
        return maintenanceAlertRepository.findAllByVehicleId(vehicleId);
    }

    @Override
    public MaintenanceAlert updateAlertStatus(final String maintenanceAlertId, final AlertStatus newStatus) {
        final MaintenanceAlert alert = getAlertOrThrow(maintenanceAlertId);
        alert.setAlertStatus(newStatus);
        alert.setUpdatedAt(OffsetDateTime.now());
        final MaintenanceAlert updatedAlert = maintenanceAlertRepository.save(alert);
        subscriptionService.publishAlert(updatedAlert);
        return updatedAlert;
    }

    @Override
    public MaintenanceAlert notifySoftwareUpdateAvailable(final String vehicleId,final String message) {
        return createMaintenanceAlert(vehicleId, AlertType.SOFTWARE_UPDATE, message);
    }

}
