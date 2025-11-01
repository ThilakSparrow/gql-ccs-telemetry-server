package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class InvalidSpeedException extends GraphQLException {
    public InvalidSpeedException(String message){
        super(message);
    }
}
