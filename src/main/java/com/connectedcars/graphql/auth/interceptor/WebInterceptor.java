package com.connectedcars.graphql.auth.interceptor;

import org.springframework.graphql.server.WebGraphQlInterceptor;
import org.springframework.graphql.server.WebGraphQlRequest;
import org.springframework.graphql.server.WebGraphQlResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class WebInterceptor implements WebGraphQlInterceptor {
    @Override
    public Mono<WebGraphQlResponse> intercept(WebGraphQlRequest request, Chain chain) {
        printRequest(request);
        return chain.next(request);
    }

    private void printRequest(WebGraphQlRequest request) {
        System.out.println("::::::::::::::::::::::::::::::");
        System.out.println("::::   Request Document   ::::");
        System.out.println(request.getDocument());
        System.out.println("::::::::::::::::::::::::::::::");
    }
}
