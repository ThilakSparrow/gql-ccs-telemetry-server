package com.connectedcars.graphql.exception.execptions;

import graphql.GraphQLException;
import lombok.Getter;
import org.springframework.graphql.execution.ErrorType;

import java.io.Serial;
import java.time.LocalDateTime;

@Getter
public abstract class CustomGraphQLException extends GraphQLException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final LocalDateTime timeStamp;
    private final int httpStatusCode;
    private final ErrorType errorType;
    private final String error;
    private final String detailedMessage;

    protected CustomGraphQLException(String message, int httpStatusCode, String error, ErrorType errorType) {
        super(message);
        this.timeStamp = LocalDateTime.now();
        this.httpStatusCode = httpStatusCode;
        this.errorType = errorType;
        this.error = error;
        this.detailedMessage = message;
    }

    protected CustomGraphQLException(String message, int httpStatusCode, String error, ErrorType errorType, Throwable cause) {
        super(message, cause);
        this.timeStamp = LocalDateTime.now();
        this.httpStatusCode = httpStatusCode;
        this.errorType = errorType;
        this.error = error;
        this.detailedMessage = message;
    }
}