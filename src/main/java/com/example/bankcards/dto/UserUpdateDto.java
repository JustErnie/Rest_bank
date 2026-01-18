package com.example.bankcards.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Optional;

@Schema(description = "DTO для изменения данных пользователя")
public class UserUpdateDto {

    @Schema(description = "ID пользователя")
    @JsonProperty("id")
    private Long id;

    @Schema(description = "Имя пользователя")
    @JsonProperty("name")
    private String name;

    public UserUpdateDto() {
    }

    public Optional<Long> getId() {
        return Optional.ofNullable(id);
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Optional<String> getName() {
        return Optional.ofNullable(name);
    }

    public void setName(String name) {
        this.name = name;
    }
}
