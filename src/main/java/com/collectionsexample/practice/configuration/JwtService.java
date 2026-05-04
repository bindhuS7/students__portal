package com.collectionsexample.practice.configuration;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Function;

@Component
@Slf4j
public class JwtService {

    private final String security = "U29tZVNlY3VyZUtleUZvckpXVFNpZ25pbmdBbmRWZXJpZnlpbmchIQ==";
    private final long expiration = 1000L * 60 * 60 * 24;


    public String generateToken(String email) {
        log.info("entered into generated token () in jwtconfig ");
        return Jwts.builder()
                .setHeaderParam("type", "jwt")
                .setSubject(email)
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .setIssuedAt(new Date())
//                .signWith(SignatureAlgorithm.HS256, security)
                .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(security)), SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔹 Extract username
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 🔹 Validate token
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // 🔹 Extract all claims
    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }

    // 🔹 Extract claims
    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 🔹 Check expiration
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    // 🔹 Generate signing key
    private byte[] getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(security);
        return Keys.hmacShaKeyFor(keyBytes).getEncoded();
    }
}
