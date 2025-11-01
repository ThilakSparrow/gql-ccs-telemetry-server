package com.connectedcars.graphql.exception;

import com.connectedcars.graphql.exception.execptions.*;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import jakarta.validation.constraints.NotNull;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;


@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {

    private static final Map<Class<? extends Throwable>, ErrorType> ERROR_TYPE_MAP = Map.of(
            CustomGraphQLException.class, ErrorType.BAD_REQUEST,
            UsernameNotFoundException.class, ErrorType.NOT_FOUND,
            IllegalArgumentException.class, ErrorType.BAD_REQUEST,
            AccessDeniedException.class, ErrorType.FORBIDDEN,
            InvocationTargetException.class, ErrorType.INTERNAL_ERROR
    );

    @Override
    protected GraphQLError resolveToSingleError(@NotNull Throwable ex, @NotNull DataFetchingEnvironment env) {
        ErrorType errorType = ERROR_TYPE_MAP.getOrDefault(ex.getClass(), ErrorType.INTERNAL_ERROR);
        return buildGraphQLError(ex, errorType, env);
    }

    private GraphQLError buildGraphQLError(Throwable ex, ErrorType errorType, DataFetchingEnvironment env) {
        GraphqlErrorBuilder errorBuilder = GraphqlErrorBuilder.newError()
                .errorType(errorType)
                .message(ex.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation());

        if (ex instanceof CustomGraphQLException customEx) {
            Map<String, Object> extensions = Map.of(
                    "timestamp", customEx.getTimeStamp(),
                    "httpStatusCode", customEx.getHttpStatusCode(),
                    "error", customEx.getError(),
                    "message", customEx.getDetailedMessage()
            );
            errorBuilder.extensions(extensions);
        }
        return errorBuilder.build();
    }
}
