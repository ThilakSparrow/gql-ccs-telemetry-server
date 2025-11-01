package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class InvalidFuelLevelException extends GraphQLException {
    public InvalidFuelLevelException(String message){
        super(message);
    }
}
