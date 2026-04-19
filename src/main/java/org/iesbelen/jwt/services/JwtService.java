package org.iesbelen.jwt.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    // IMPORTANTE: Para HS256, la clave en Base64 debe tener al menos 256 bits (43+ caracteres)
    private static final String SECRET_KEY = "bWlfY2xhdmVfc3VwZXJfc2VjcmV0YV95X211eV9sYXJnYV9wYXJhX3NlZ3VyaWRhZF8yMDI2Cg==";

    public String generateToken(UserDetails user) {
        return Jwts.builder()
                .subject(user.getUsername()) // Antes .setSubject()
                .issuedAt(new Date(System.currentTimeMillis())) // Antes .setIssuedAt()
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24h
                .signWith(getSignInKey()) // El algoritmo se detecta automáticamente por el tipo de llave
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    private Claims extractAllClaims(String token) {
        // Nueva sintaxis para el Parser en 0.12.x
        return Jwts.parser()
                .verifyWith((SecretKey) getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload(); // Antes .getBody()
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
