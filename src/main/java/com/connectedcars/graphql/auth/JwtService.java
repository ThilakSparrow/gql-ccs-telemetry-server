package com.connectedcars.graphql.auth;

import com.connectedcars.graphql.model.user.AppUser;
import com.connectedcars.graphql.utils.CustomClaims;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    private long jwtExpiration;

    @Value("${application.security.jwt.refresh-token.expiration}")
    private long refreshExpiration;

    private Key getSignInKey() {
        final byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUsername(final String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(final String token, final Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(final String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey()).build().parseClaimsJws(token).getBody();
    }

    public String generateToken(final AppUser appUserDetails) {
        return generateToken(new HashMap<>(), appUserDetails);
    }

    public String generateToken(final Map<String, Object> extraClaims, AppUser appUserDetails) {
        return buildToken(extraClaims, appUserDetails, jwtExpiration);
    }

    public String generateRefreshToken(final AppUser appUserDetails) {
        return buildToken(new HashMap<>(), appUserDetails, refreshExpiration);
    }

    public String buildToken(final Map<String, Object> extraClaims, final AppUser appUserDetails, final long expiration) {
        return Jwts.builder().setHeader(Map.of("typ", "JWT"))
                .setId(UUID.randomUUID().toString())
                .setClaims(extraClaims)
                .setAudience("client")
                .claim(CustomClaims.ROLE.getValue(), appUserDetails.getAuthorities())
                .claim(CustomClaims.SCOPE.getValue(), appUserDetails.getScope())
                .setSubject(appUserDetails.getEmail())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256).compact();

    }

    public boolean isTokenValid(final String token, final AppUser appUserDetails) {
        if (!isTokenExpired(token)){
            final String username = extractUsername(token);
            return (username != null && username.equals(appUserDetails.getEmail()));
        }
        return false;
    }

    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }


}

