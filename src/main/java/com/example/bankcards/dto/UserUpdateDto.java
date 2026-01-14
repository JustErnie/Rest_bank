package com.example.bankcards.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Optional;

public class UserUpdateDto {

    @JsonProperty("id")
    private Long id;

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
