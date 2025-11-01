/*
package com.connectedcars.connected_cars_graphql_poc.controller;

import com.connectedcars.graphql.ConnectedCarsGraphqlPocApplication;
import com.connectedcars.graphql.model.driverBehaviour.DriverBehavior;
import com.connectedcars.graphql.resolver.DriverBehaviorController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;

import static org.assertj.core.api.Assertions.assertThat;

@GraphQlTest(DriverBehaviorController.class,)
class DriverBehaviourControllerIntTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void test_getDriverBehaviorsForId(){

        */
/*//*
/ language=GraphQL*//*

        String document = """
        query {
            getDriverBehaviorsForId(vehicleId: "V1234") {
                eventData
                eventType
                timestamp
                vehicleId
            }
        }
        """;

        graphQlTester.document(document)
                .execute()
                .path("getDriverBehaviorsForId")
                .entity(DriverBehavior.class)
                .satisfies(driverBehaviors -> {
                    assertThat(driverBehaviors).isNotNull();
                    assertThat(driverBehaviors.getVehicle().getVehicleId()).isEqualTo("V1234");
                    assertThat(driverBehaviors.getEventData()).isNotEmpty();
                    assertThat(driverBehaviors.getEventType()).isNotNull();
                    assertThat(driverBehaviors.getTimestamp()).isNotNull();
                });

    }

}
*/
