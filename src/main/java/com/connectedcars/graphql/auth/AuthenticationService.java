package com.connectedcars.graphql.auth;

import com.connectedcars.graphql.exception.execptions.DuplicateEntryException;
import com.connectedcars.graphql.input.AuthenticationInput;
import com.connectedcars.graphql.input.RegisterInput;
import com.connectedcars.graphql.model.user.AppUser;
import com.connectedcars.graphql.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(final RegisterInput registerInput) {
        checkExistingUser(registerInput.username());
        final AppUser user = AppUser.builder()
                .userId(UUID.randomUUID().toString())
                .username(registerInput.username())
                .email(registerInput.email())
                .password(passwordEncoder.encode(registerInput.password()))
                .role(registerInput.role())
                .scope(registerInput.scope())
                .build();
        userRepository.save(user);
        return new AuthResponse(jwtService.generateToken(user),jwtService.generateRefreshToken(user));
    }

    public AuthResponse authenticate (final AuthenticationInput authenticationInput){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationInput.email(),authenticationInput.password()));
        final AppUser user = userRepository.findByEmail(authenticationInput.email())
                .orElseThrow( () -> new UsernameNotFoundException("User not Found :("));
        return new AuthResponse(jwtService.generateToken(user), jwtService.generateRefreshToken(user));
    }

    private void checkExistingUser(final String username){
        userRepository.findByEmail(username).ifPresent(user -> {
            throw new DuplicateEntryException("The provided email is already registered. Please use a different email.", HttpStatus.BAD_REQUEST.value());
        });
    }
}
