package com.songk.common.http.error;

import com.songk.common.http.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public interface ErrorResponseType {
    HttpStatus getHttpStatusCode();
    String getCode();
    String getMessage();

    default ResponseEntity<ApiResponse.Failure> toResponseEntity() {
        return ResponseEntity
                .status(getHttpStatusCode())
                .body(new ApiResponse.Failure(getCode(), getMessage()));
    }

    default ResponseEntity<ApiResponse.Failure> toResponseEntityWithMessage(String message) {
        return ResponseEntity
                .status(getHttpStatusCode())
                .body(new ApiResponse.Failure(getCode(), message));
    }
}
