package com.connectedcars.graphql.exception.execptions;

import org.springframework.graphql.execution.ErrorType;
import org.springframework.http.HttpStatus;

public class DataNotFoundException extends CustomGraphQLException {

    private static final String DEFAULT_NOT_FOUND_MESSAGE = "The requested data was not found.";
    private static final int NOT_FOUND_CODE = HttpStatus.NOT_FOUND.value();

    public DataNotFoundException(String message) {
        super(message, NOT_FOUND_CODE, DEFAULT_NOT_FOUND_MESSAGE, ErrorType.NOT_FOUND);
    }

    public DataNotFoundException(String message, int httpStatusCode) {
        super(message, httpStatusCode, DEFAULT_NOT_FOUND_MESSAGE, ErrorType.NOT_FOUND);
    }

    public DataNotFoundException(String message, Throwable cause) {
        super(message, NOT_FOUND_CODE, DEFAULT_NOT_FOUND_MESSAGE,ErrorType.NOT_FOUND, cause);
    }
}