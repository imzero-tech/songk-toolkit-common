package com.songk.common.jwt.exception;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public class JwtException extends RuntimeException {

    protected JwtException(String message, Throwable cause) {
        super(message, cause);
    }
}
