package com.training.ecommerce.security;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtUtil {
    private static final String SECURITY_KEY = "MySuperSecureJwtSigningKeyThatIsAtLeast32BytesLong!@#$%";

    public static String generateToken(String username){

        return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 60 * 60 * 1000))
        .signWith(SignatureAlgorithm.HS256, SECURITY_KEY)
        .compact();
    }
}