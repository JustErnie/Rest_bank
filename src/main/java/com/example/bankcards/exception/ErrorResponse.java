package com.example.bankcards.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Ответ направленный пользователю глобальным обработчиком ошибок")
public class ErrorResponse {

    @Schema(description = "Код ошибки")
    private String code;

    @Schema(description = "Сообщение ошибки")
    private String message;

    @Schema(description = "URL вызвавщий ошибку")
    private String path;

    @Schema(description = "Время возникновения ошибки")
    private LocalDateTime timestamp;

    public ErrorResponse(String code, String message, String path) {
        this.code = code;
        this.message = message;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
