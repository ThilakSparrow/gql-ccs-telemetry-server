package com.connectedcars.graphql.repository;

import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverBehaviourRepository extends JpaRepository<DriverBehavior, Long> {

    @Query("SELECT db FROM DriverBehavior db WHERE db.vehicle.vehicleId = :vehicleId")
    List<DriverBehavior> findAllByVehicleId(@Param("vehicleId") String vehicleId);
}

