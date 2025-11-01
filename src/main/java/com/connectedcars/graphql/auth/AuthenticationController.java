package com.connectedcars.graphql.auth;

import com.connectedcars.graphql.input.AuthenticationInput;
import com.connectedcars.graphql.input.RegisterInput;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @MutationMapping
    public AuthResponse register(@Argument final RegisterInput registerInput){
        return authenticationService.register(registerInput);
    }

    @MutationMapping
    public AuthResponse login(@Argument final AuthenticationInput authenticationInput){
        return authenticationService.authenticate(authenticationInput);
    }


}
