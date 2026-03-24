package com.songk.common.jwt;

import com.songk.common.jwt.exception.ParseJwtFailedException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Map;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public final class JwtParser {

    private final SecretKey secretKey;

    public JwtParser(String rawKeyStr) {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(rawKeyStr));
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> parse(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            throw new com.songk.common.jwt.exception.ExpiredJwtException(null, e);
        } catch (io.jsonwebtoken.JwtException e) {
            // UnsupportedJwtException – if the claimsJws argument does not represent an Claims JWS
            // MalformedJwtException – if the claimsJws string is not a valid JWS
            // SignatureException – if the claimsJws JWS signature validation fails
            // IllegalArgumentException – if the claimsJws string is null
            throw new ParseJwtFailedException("failed to parse jwt: " + token, e);
        }
    }
}
