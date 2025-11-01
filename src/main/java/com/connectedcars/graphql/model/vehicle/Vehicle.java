package com.connectedcars.graphql.model.vehicle;

import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String vehicleId;
    private String brand;
    private String model;
    private String variant;
    private String engineType;
    private String fuelType;
    private Integer year;

    @OneToOne(mappedBy = "vehicle" , cascade = CascadeType.ALL)
    private DriverBehavior driverBehavior;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<MaintenanceAlert> maintenanceAlerts;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<VehicleTelemetry> vehicleTelemetry;

    private double currentMileage;
    private OffsetDateTime lastServiceDate;
    private double lastServiceMileage;

    public Vehicle(Vehicle vehicle) {
        this.id = vehicle.id;
        this.vehicleId = vehicle.vehicleId;
        this.brand = vehicle.brand;
        this.model = vehicle.model;
        this.variant = vehicle.variant;
        this.engineType = vehicle.engineType;
        this.fuelType = vehicle.fuelType;
        this.year = vehicle.year;
        this.driverBehavior = vehicle.driverBehavior;
        this.maintenanceAlerts = vehicle.maintenanceAlerts;
        this.vehicleTelemetry = vehicle.vehicleTelemetry;
        this.currentMileage = vehicle.currentMileage;
        this.lastServiceDate = vehicle.lastServiceDate;
        this.lastServiceMileage = vehicle.lastServiceMileage;
    }
}
