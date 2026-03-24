package com.songk.common.http;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * Project : common
 * Create by zero on 2026. 3. 23.
 * Git : https://git.nwz.kr
 */
public class ApiResponse {
    public static class Body {
        @JsonProperty("success")
        private final boolean success;

        public Body(boolean success) {
            this.success = success;
        }

        public boolean isSuccess() {
            return success;
        }
    }

    public static final class Success<T> extends Body {
        @JsonProperty("data")
        private final T data;

        public Success(T data) {
            super(true);
            this.data = data;
        }

        public T getData() {
            return data;
        }
    }

    public static final class Failure extends Body {
        @JsonProperty("code")
        private final String code;

        @JsonProperty("message")
        private final String message;

        public Failure(String code, String message) {
            super(false);
            this.code = code;
            this.message = message;
        }

        public String getCode() {
            return code;
        }

        public String getMessage() {
            return message;
        }
    }

    public record Paginated<T>(
            @JsonProperty("contents") List<T> contents,
            @JsonProperty("has_next_page") boolean hasNextPage,
            @JsonProperty("total_count") long totalCount
    ) {}

    public static final class PaginatedBody<T> extends Body {
        @JsonProperty("data")
        private final Paginated<T> data;

        public PaginatedBody(Paginated<T> data) {
            super(true);
            this.data = data;
        }

        public Paginated<T> getData() {
            return data;
        }
    }
}
