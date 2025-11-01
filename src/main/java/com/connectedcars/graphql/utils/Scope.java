package com.connectedcars.graphql.utils;

import lombok.Getter;

@Getter
public enum Scope {
    READ("read"),
    WRITE("write");

    private final String value;

    Scope(String value){
        this.value = value;
    }
}
