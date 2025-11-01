package com.connectedcars.graphql.repository;

import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleTelemetryRepository extends JpaRepository<VehicleTelemetry, Long> {

    @Query("SELECT db FROM VehicleTelemetry db WHERE db.vehicle.vehicleId = :vehicleId")
    List<VehicleTelemetry> findAllByVehicleId(String vehicleId);

    @Modifying
    @Query("DELETE FROM VehicleTelemetry vt WHERE vt.vehicle.vehicleId = :vehicleId")
    void deleteAllByVehicleId(@Param("vehicleId") String vehicleId);

}
