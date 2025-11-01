package com.connectedcars.graphql.utils;

import lombok.Getter;

@Getter
public enum CustomClaims {
    ROLE("role"),
    SCOPE("scope");

    private final String value;

    CustomClaims(String value){
        this.value = value;
    }
}
