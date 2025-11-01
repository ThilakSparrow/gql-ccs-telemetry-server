//package com.connectedcars.connected_cars_graphql_poc.directives;
//
//import graphql.schema.*;
//import graphql.schema.idl.SchemaDirectiveWiring;
//import graphql.schema.idl.SchemaDirectiveWiringEnvironment;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//public class ValidateVehicleIdDirective implements SchemaDirectiveWiring {
//
//    @Override
//    public GraphQLArgument onArgument(SchemaDirectiveWiringEnvironment<GraphQLArgument> environment) {
//
//        GraphQLArgument argument = environment.getElement();
//        System.out.println(" Argument : " + argument);
//
//        // Skipping fields for which directive auth is not applied as this is called for every field.
//        if (environment.getAppliedDirective("validateVehicleId") == null) {
//            return argument;
//        }
//
//        GraphQLAppliedDirective appliedDirective = environment.getAppliedDirective("validateVehicleId");
//        System.out.println(" Applied Directive : " + appliedDirective);
//
//        if (appliedDirective != null) {
//            String errorMessage = appliedDirective.getArgument("errorMessage").getValue();
//            System.out.println(" Applied Directives argument : " + errorMessage);
//
//
//            DataFetcher<?> originalFetcher = environment.getFieldDataFetcher();
//            DataFetcher<Object> validatingFetcher = dataFetchingEnvironment -> {
//                validateVehicleId(dataFetchingEnvironment, argument.getName(), errorMessage);
//                return originalFetcher.get(dataFetchingEnvironment);
//            };
//
//            environment.getCodeRegistry().dataFetcher(
//                    environment.getFieldsContainer(),
//                    environment.getFieldDefinition(),
//                    validatingFetcher
//            );
//
//            return argument.transform(builder -> builder.
//                    clearDirectives().withAppliedDirective((
//                                    GraphQLAppliedDirective
//                                            .newDirective()
//                                            .name("validateVehicleId")
//                                            .argument(GraphQLAppliedDirectiveArgument.newArgument()
//                                                    .name("errorMessage")
//                                                    .valueProgrammatic(errorMessage)
//                                                    .build())
//                                            .build()
//                            )
//                    )
//            );
//        }
//        return argument;
//    }
//
////    @Override
////    public GraphQLFieldDefinition onField(SchemaDirectiveWiringEnvironment<GraphQLFieldDefinition> environment) {
////        var field = environment.getElement();
////        var parentType = environment.getFieldsContainer();
////        var fieldCoordinates = FieldCoordinates.coordinates(parentType.getName(), field.getName());
////
////        // build a data fetcher that first checks authorisation roles before then calling the original data fetcher
////        var originalDataFetcher = environment.getCodeRegistry().getDataFetcher(fieldCoordinates, field);
////
////        DataFetcher<?> newDataFetcher = dataFetchingEnvironment -> {
////            String argumentName = environment.getAppliedDirective().getArgument("validateVehicleId").getValue();
////            String errorMessage = environment.getAppliedDirective().getArgument("errorMessage").getValue();
////            validateVehicleId(dataFetchingEnvironment, argumentName, errorMessage);
////            return originalDataFetcher.get(dataFetchingEnvironment);
////        };
////
////        environment.getCodeRegistry().dataFetcher(FieldCoordinates.coordinates(environment.getFieldsContainer(), field), newDataFetcher);
////        return field;
////    }
//
//    private void validateVehicleId(DataFetchingEnvironment env, String argumentName, String errorMessage) {
//        Object vehicleId = env.getArgument(argumentName);
//
//        if (vehicleId == null || vehicleId.toString().isBlank()) {
//            log.warn("Validation failed for argument '{}': Vehicle ID is null or blank. Error message: {}", argumentName, errorMessage);
//            throw new IllegalArgumentException(errorMessage);
//        } else {
//            log.debug("Successfully validated vehicle ID for argument '{}'", argumentName);
//        }
//    }
//}
