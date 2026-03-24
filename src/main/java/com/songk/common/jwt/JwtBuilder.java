package com.songk.common.jwt;

import com.songk.common.jwt.exception.BuildJwtFailedException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.MacAlgorithm;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public final class JwtBuilder {

    private final long expiresInMillis;
    private final SecretKey secretKey;

    public JwtBuilder(long expiresInMillis, String rawKeyStr) {
        this.expiresInMillis = expiresInMillis;
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(rawKeyStr));
    }

    public String build(Map<String, Object> claims) {
        long now = System.currentTimeMillis();
        try {
            return Jwts.builder()
                    .header()
                    .add("typ", "JWT")
                    .and()
                    .claims(claims)
                    .expiration(new Date(now + expiresInMillis))
                    .issuedAt(new Date(now))
                    .signWith(secretKey)
                    .compact();
        } catch (io.jsonwebtoken.JwtException e) {
            throw new BuildJwtFailedException("failed to build jwt, claims: " + claims, e);
        }
    }

    public static int minKeyStringLength(MacAlgorithm algorithm) {
        int bits = switch (algorithm.getId()) {
            case "HS256" -> 256;
            case "HS384" -> 384;
            case "HS512" -> 512;
            default -> throw new IllegalArgumentException("Unsupported algorithm: " + algorithm.getId());
        };
        return (bits + 5) / 6;
    }
}