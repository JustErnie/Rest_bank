package com.example.bankcards.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Ответ пользователю содержащий JWT")
public class AuthResponse {

    @Schema(description = "JWT-токен")
    @JsonProperty("token")
    private final String token;

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
