package com.connectedcars.graphql.model.vehicleTelemetry;

import com.connectedcars.graphql.model.vehicle.Vehicle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class VehicleTelemetry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicleId", referencedColumnName = "vehicleId")
    private Vehicle vehicle;

    private OffsetDateTime timestamp;
    private Double speed;

    @Embedded
    private Location location;

    private Double fuelLevel;

    private Double batteryLevel;

    private Double tirePressure;

    private Double mileage;

    private Double engineTemperature;

    private Double oilLevel;

    private Boolean checkEngineLight;

}