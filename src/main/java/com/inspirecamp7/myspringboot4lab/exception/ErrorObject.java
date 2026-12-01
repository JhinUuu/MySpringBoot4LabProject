package com.inspirecamp7.myspringboot4lab.exception;

import java.time.LocalDateTime;

public class ErrorObject {

    private final int statusCode;
    private final String message;
    private final LocalDateTime timestamp;

    public ErrorObject(int statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatusCode() { return statusCode; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
