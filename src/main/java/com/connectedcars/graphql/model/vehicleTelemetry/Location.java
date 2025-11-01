package com.connectedcars.graphql.model.vehicleTelemetry;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Location {
    private Double longitude;
    private Double latitude;
}
