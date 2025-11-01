package com.connectedcars.graphql.auth;

public record AuthResponse(String accessToken, String refreshToken) {
}
