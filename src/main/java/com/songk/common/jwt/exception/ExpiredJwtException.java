package com.songk.common.jwt.exception;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public final class ExpiredJwtException extends JwtException {

    public ExpiredJwtException(String message, Throwable cause) {
        super(message, cause);
    }
}