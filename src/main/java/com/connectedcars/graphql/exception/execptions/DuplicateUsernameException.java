package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class DuplicateUsernameException extends GraphQLException {
    public DuplicateUsernameException(String message){
        super(message);
    }
}
