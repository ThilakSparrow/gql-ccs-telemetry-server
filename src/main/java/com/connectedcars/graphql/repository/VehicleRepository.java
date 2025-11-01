package com.connectedcars.graphql.repository;

import com.connectedcars.graphql.model.vehicle.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle,Long > {

    @Query("SELECT v FROM Vehicle v WHERE v.vehicleId = :vehicleId")
    Optional<Vehicle> findByVehicleId(@Param("vehicleId") String vehicleId);

    void deleteByVehicleId(String vehicleId);
}
