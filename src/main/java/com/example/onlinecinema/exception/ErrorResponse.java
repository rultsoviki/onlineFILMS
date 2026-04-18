package com.example.onlinecinema.exception;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ErrorResponse {
    private int status;           // 400, 404, 500
    private String message;       // "Ошибка валидации"
    private String path;          // "/api/users/register"
    private LocalDateTime timestamp;

    public ErrorResponse(int status, String message, String path) {
        this.status = status;
        this.message = message;
        this.path = path;
        this.timestamp = LocalDateTime.now();

    }
}
