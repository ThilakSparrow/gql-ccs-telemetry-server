package com.connectedcars.graphql.service.serviceImpl;

import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.model.driverBehaviour.EventType;
import com.connectedcars.graphql.repository.DriverBehaviourRepository;
import com.connectedcars.graphql.service.DriverBehaviorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class DriverBehaviorServiceImpl implements DriverBehaviorService {

    private final DriverBehaviourRepository driverBehaviourRepository;
    private final VehicleServiceImpl vehicleService;

    public DriverBehavior addDriverBehaviour(final String vehicleId,
                                             final EventType eventType,
                                             final String eventData) {
        final DriverBehavior driverBehavior = createDriverBehaviourObject(vehicleId,eventType,eventData);
        return driverBehaviourRepository.save(driverBehavior);
    }

    private DriverBehavior createDriverBehaviourObject(final String vehicleId, final EventType eventType, final String eventData){
        return DriverBehavior.builder()
                .vehicle(vehicleService.fetchVehicleByVehicleId(vehicleId))
                .timestamp(OffsetDateTime.now())
                .eventType(eventType)
                .eventData(eventData)
                .build();
    }


    public List<DriverBehavior> getDriverBehaviour(String vehicleId){
        return driverBehaviourRepository.findAllByVehicleId(vehicleId);
    }

}
