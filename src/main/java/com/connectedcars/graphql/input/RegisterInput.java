package com.connectedcars.graphql.input;


import com.connectedcars.graphql.model.user.Role;

public record RegisterInput(String username,
                            String email,
                            String password,
                            Role role,
                            String scope) {
}
