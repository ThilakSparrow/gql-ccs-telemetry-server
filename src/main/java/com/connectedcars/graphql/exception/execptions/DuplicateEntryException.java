package com.connectedcars.graphql.exception.execptions;

import org.springframework.graphql.execution.ErrorType;
import org.springframework.http.HttpStatus;

public class DuplicateEntryException extends CustomGraphQLException {

    private static final String DEFAULT_DUPLICATE_ENTRY_MESSAGE = "The data provided already exists in the system. Please use different data or verify the existing entries.";
    private static final int BAD_REQUEST_CODE = HttpStatus.BAD_REQUEST.value();

    public DuplicateEntryException(String message) {
        super(message, BAD_REQUEST_CODE, DEFAULT_DUPLICATE_ENTRY_MESSAGE, ErrorType.BAD_REQUEST);
    }

    public DuplicateEntryException(String message, int httpStatusCode) {
        super(message, httpStatusCode, DEFAULT_DUPLICATE_ENTRY_MESSAGE,ErrorType.BAD_REQUEST);
    }

    public DuplicateEntryException(String message, Throwable cause) {
        super(message, BAD_REQUEST_CODE, DEFAULT_DUPLICATE_ENTRY_MESSAGE,ErrorType.BAD_REQUEST, cause);
    }
}
