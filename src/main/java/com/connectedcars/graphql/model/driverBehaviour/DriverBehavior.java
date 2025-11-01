package com.connectedcars.graphql.model.driverBehaviour;

import com.connectedcars.graphql.model.vehicle.Vehicle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;


/**
 * Represents a driver's behavior event associated with a specific vehicle.
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class DriverBehavior {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "vehicleId", referencedColumnName = "vehicleId")
    private Vehicle vehicle;

    private OffsetDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private EventType eventType;
    private String eventData;

}