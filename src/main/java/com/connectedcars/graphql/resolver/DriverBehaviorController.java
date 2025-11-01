package com.connectedcars.graphql.resolver;

import com.connectedcars.graphql.aop.SecuredScope;
import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.model.driverBehaviour.EventType;
import com.connectedcars.graphql.service.serviceImpl.DriverBehaviorServiceImpl;
import com.connectedcars.graphql.utils.Scope;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@Controller
@CrossOrigin
@RequiredArgsConstructor
public class DriverBehaviorController {

    private final DriverBehaviorServiceImpl driverBehaviorServiceImpl;

    @MutationMapping
    @SecuredScope(scope = Scope.WRITE)
    public DriverBehavior addDriverBehaviour(@Argument String vehicleId, @Argument EventType eventType, @Argument String eventData){
        return driverBehaviorServiceImpl.addDriverBehaviour(vehicleId, eventType, eventData);
    }

    @QueryMapping
    @SecuredScope(scope = Scope.READ)
    public List<DriverBehavior> getDriverBehaviorsForId(@Argument String vehicleId){
        return driverBehaviorServiceImpl.getDriverBehaviour(vehicleId);
    }


}
