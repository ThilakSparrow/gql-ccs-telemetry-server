package com.connectedcars.graphql.auth;

import com.connectedcars.graphql.model.user.AppUser;
import com.connectedcars.graphql.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public AppUser loadUserByUsername(final String email) throws RuntimeException {
     return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(String.format("Username [%s] Not Found ", email)));
    }
}