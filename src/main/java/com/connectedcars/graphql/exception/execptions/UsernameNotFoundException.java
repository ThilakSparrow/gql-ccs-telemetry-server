package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;

public class UsernameNotFoundException extends GraphQLException {
    public UsernameNotFoundException(String message){
        super(message);
    }
}
