package com.connectedcars.graphql.repository;

import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaintenanceAlertRepository extends JpaRepository<MaintenanceAlert, Long> {

    @Query("SELECT db FROM MaintenanceAlert db WHERE db.vehicle.vehicleId = :vehicleId")
    List<MaintenanceAlert> findAllByVehicleId(String vehicleId);

    Optional<MaintenanceAlert> findByMaintenanceAlertId(String maintenanceAlertId);
}
