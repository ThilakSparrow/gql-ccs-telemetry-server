package com.connectedcars.graphql.aop;

import com.connectedcars.graphql.utils.Scope;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Aspect
@Component
@Slf4j
@RequiredArgsConstructor
public class SecuredScopeAspect {

    private final HttpServletRequest request;

    @Around("@annotation(SecuredScope)")
    public Object checkScope(final ProceedingJoinPoint joinPoint) throws Throwable {
        SecuredScope securedScope = ((MethodSignature) joinPoint.getSignature()).getMethod().getAnnotation(SecuredScope.class);
        String scope = (String) request.getAttribute("scope");
        if (scope == null) throw new AccessDeniedException("No scope found in token");
        final Set<String> tokenScopes = Arrays.stream(scope.split(" ")).collect(Collectors.toSet());
        for (final Scope requiredScope : securedScope.scope()) {
            if (!tokenScopes.contains(requiredScope.getValue()))
                throw new AccessDeniedException(String.format("Access denied: missing required scope [%s]" ,requiredScope));
        }
        return joinPoint.proceed();
    }
}
