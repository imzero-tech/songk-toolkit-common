package com.songk.common.http.error;

import org.springframework.http.HttpStatus;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public enum CommonErrorResponseType implements ErrorResponseType {

    NO_HANDLER_FOUND(HttpStatus.OK, "존재하지 않는 리소스에 대한 요청입니다."),

    // HttpMessageNotReadableException 혹은 MethodArgumentNotValidException 등의 경우
    MALFORMED_REQUEST(HttpStatus.OK, "요청 형식이 잘못되었습니다."),

    // Jwt 관련
    NO_BEARER_TOKEN(HttpStatus.OK, "토큰이 포함되지 않은 요청입니다."),
    INVALID_ACCESS_TOKEN(HttpStatus.OK, "유효하지 않은 액세스 토큰입니다."),
    ACCESS_TOKEN_EXPIRED(HttpStatus.OK, "액세스 토큰이 만료되었습니다. 다시 로그인 해주세요."),

    // 5XX
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "요청에 실패했습니다.");

    private final HttpStatus httpStatusCode;
    private final String message;

    CommonErrorResponseType(HttpStatus httpStatusCode, String message) {
        this.httpStatusCode = httpStatusCode;
        this.message = message;
    }

    @Override
    public HttpStatus getHttpStatusCode() {
        return httpStatusCode;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public String getCode() {
        return this.name();
    }
}
