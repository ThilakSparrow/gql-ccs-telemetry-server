package com.connectedcars.graphql.service;

import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.model.driverBehaviour.EventType;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DriverBehaviorService {
    DriverBehavior addDriverBehaviour(String vehicleId, EventType eventType, String eventData);
    List<DriverBehavior> getDriverBehaviour(String vehicleId);
}
