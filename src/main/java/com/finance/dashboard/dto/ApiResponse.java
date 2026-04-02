package com.finance.dashboard.dto;

import java.time.LocalDateTime;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    private ApiResponse(Builder<T> b) {
        this.success = b.success; this.message = b.message;
        this.data = b.data;
        this.timestamp = b.timestamp != null ? b.timestamp : LocalDateTime.now();
    }

    public static <T> Builder<T> builder() { return new Builder<>(); }

    public static class Builder<T> {
        private boolean success; private String message; private T data;
        private LocalDateTime timestamp;

        public Builder<T> success(boolean v)        { this.success = v; return this; }
        public Builder<T> message(String v)         { this.message = v; return this; }
        public Builder<T> data(T v)                 { this.data = v; return this; }
        public Builder<T> timestamp(LocalDateTime v){ this.timestamp = v; return this; }
        public ApiResponse<T> build()               { return new ApiResponse<>(this); }
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder().success(true).message(message).data(data).build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder().success(false).message(message).build();
    }

    public boolean isSuccess()           { return success; }
    public String getMessage()           { return message; }
    public T getData()                   { return data; }
    public LocalDateTime getTimestamp()  { return timestamp; }
}
