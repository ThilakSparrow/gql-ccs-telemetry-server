package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class InvalidLatitudeException extends GraphQLException {
    public InvalidLatitudeException(String message){
        super(message);
    }
}

