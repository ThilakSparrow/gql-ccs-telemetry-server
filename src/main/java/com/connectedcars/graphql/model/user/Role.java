package com.connectedcars.graphql.model.user;

public enum Role {
    USER("User"),
    ADMIN("Admin");

    private final String role;

    Role(String role) {
        this.role = role;
    }
}
