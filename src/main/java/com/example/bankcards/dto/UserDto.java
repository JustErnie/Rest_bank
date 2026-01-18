package com.example.bankcards.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO представляющий пользователя")
public class UserDto {

    @Schema(description = "ID пользователя")
    @JsonProperty("id")
    private final long id;

    @Schema(description = "Имя пользователя")
    @JsonProperty("name")
    private final String name;

    @JsonCreator
    public UserDto(@JsonProperty("id") long id,
                   @JsonProperty("name") String name) {
        this.id = id;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
