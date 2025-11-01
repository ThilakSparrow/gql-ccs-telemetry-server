package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class DuplicateMaintenanceAlertException extends GraphQLException {
    public DuplicateMaintenanceAlertException(String message){
        super(message);
    }
}
