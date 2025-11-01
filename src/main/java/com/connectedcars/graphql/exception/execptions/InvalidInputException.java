package com.connectedcars.graphql.exception.execptions;

import org.springframework.graphql.execution.ErrorType;
import org.springframework.http.HttpStatus;

public class InvalidInputException extends CustomGraphQLException {

    private static final String DEFAULT_INVALID_INPUT_MESSAGE = "The provided input is invalid. Please review the input data and try again.";
    private static final int BAD_REQUEST_CODE = HttpStatus.BAD_REQUEST.value();

    public InvalidInputException(String message) {
        super(message, BAD_REQUEST_CODE, DEFAULT_INVALID_INPUT_MESSAGE, ErrorType.BAD_REQUEST);
    }

    public InvalidInputException(String message, int httpStatusCode) {
        super(message, httpStatusCode, DEFAULT_INVALID_INPUT_MESSAGE,ErrorType.BAD_REQUEST);
    }

    public InvalidInputException(String message, Throwable cause) {
        super(message, BAD_REQUEST_CODE, DEFAULT_INVALID_INPUT_MESSAGE,ErrorType.BAD_REQUEST, cause);
    }
}
