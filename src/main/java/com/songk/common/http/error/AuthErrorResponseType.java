package com.songk.common.http.error;

import org.springframework.http.HttpStatus;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public enum AuthErrorResponseType implements ErrorResponseType {

    // auth-common
    MEMBER_DOES_NOT_ENROLLED(HttpStatus.OK, "등록되지 않는 계정입니다."),
    WITHDRAWN_ACCOUNT(HttpStatus.OK, "탈퇴 처리가 된 계정입니다."),
    WRONG_PASSWORD(HttpStatus.OK, "패스워드를 잘못 입력하였습니다."),

    // verify
    VERIFICATION_REQUEST_EXPIRED(HttpStatus.OK, "인증 메일이 만료되었습니다."),
    REQUEST_ALREADY_VERIFIED(HttpStatus.OK, "이미 인증이 완료되었습니다."),
    VERIFICATION_REQUEST_REVOKED(HttpStatus.OK, "유효하지 않은 요청입니다."),
    VERIFICATION_REQUEST_FAILED(HttpStatus.OK, "인증에 실패했습니다."),

    // sign-up
    ALREADY_SIGNED_UP_EMAIL(HttpStatus.OK, "이미 회원 가입이 완료된 이메일입니다."),
    ALREADY_SIGNED_UP_OAUTH(HttpStatus.OK, "이미 간편 로그인을 위한 회원가입이 완료되었습니다."),
    INVALID_OAUTH_ACCESS_TOKEN(HttpStatus.OK, "간편 로그인을 위한 액세스 토큰이 유효하지 않습니다."),

    // sign-in
    EMAIL_AUTHENTICATION_FAILED(HttpStatus.OK, "잘못된 이메일, 패스워드입니다."),
    OAUTH_ACCOUNT_NOT_FOUND(HttpStatus.OK, "등록되지 않는 간편 로그인 계정입니다."),

    // refresh
    INVALID_REFRESH_TOKEN(HttpStatus.OK, "유효하지 않은 리프레시 토큰입니다."),
    REFRESH_TOKEN_EXPIRED(HttpStatus.OK, "리프레시 토큰이 만료되었습니다. 다시 로그인 해주세요."),

    // reset password
    SAME_PASSWORD(HttpStatus.OK, "이전과 동일한 패스워드입니다."),

    // withdrawal
    ALREADY_WITHDRAWN_ACCOUNT(HttpStatus.OK, "이미 탈퇴 처리가 완료된 계정입니다.");

    private final HttpStatus httpStatusCode;
    private final String message;

    AuthErrorResponseType(HttpStatus httpStatusCode, String message) {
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
