
package com.moatazuniversity.moataz_university_backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Objects;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-ms}")
    private long expirationMs;


    // 1. Generate JWT Token
    public String generateToken(String studentNumber) {

        Date now = new Date();

        Date expiration = new Date(
                now.getTime() + expirationMs
        );

        return Jwts.builder()
                .subject(studentNumber)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(getSigningKey())
                .compact();
    }


    // 2. Extract Student Number
    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();
    }


    // 3. Validate JWT Token
    public boolean isTokenValid(
            String token,
            UserDetails userDetails
    ) {

        try {

            Claims claims = extractAllClaims(token);

            String studentNumber = claims.getSubject();

            Date expiration = claims.getExpiration();

            return Objects.equals(
                    studentNumber,
                    userDetails.getUsername()
            )
                    && expiration != null
                    && expiration.after(new Date())
                    && userDetails.isEnabled();

        } catch (JwtException | IllegalArgumentException exception) {

            return false;
        }
    }


    // 4. Extract All Claims
    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    // 5. Get Secret Signing Key
    private SecretKey getSigningKey() {

        byte[] keyBytes = Decoders.BASE64.decode(secret);

        return Keys.hmacShaKeyFor(keyBytes);
    }

}
