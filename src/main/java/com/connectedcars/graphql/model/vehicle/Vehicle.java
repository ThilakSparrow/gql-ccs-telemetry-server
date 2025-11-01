package com.connectedcars.graphql.model.vehicle;

import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.model.maintenanceAlert.MaintenanceAlert;
import com.connectedcars.graphql.model.vehicleTelemetry.VehicleTelemetry;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    public Vehicle(String vehicleId, String brand, String model, String variant, String engineType, String fuelType, Integer year) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.variant = variant;
        this.engineType = engineType;
        this.fuelType = fuelType;
        this.year = year;
    }
}
