package com.auth_service.service;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;


@Service
public class JwtService {


    @Value("${jwt.secret}")
    private String secret;


    @Value("${jwt.issuer}")
    private String issuer;


    @Value("${jwt.expiresMinutes}")
    private int expiresMinutes;


    public String generateToken(String username) {
        Instant now = Instant.now();
        Instant expiry = now.plus(expiresMinutes, ChronoUnit.MINUTES);


        return Jwts.builder()
                .setHeaderParam("typ", "JWT")
                .setIssuer(issuer)
                .setSubject(username)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiry))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .compact();
    }
}