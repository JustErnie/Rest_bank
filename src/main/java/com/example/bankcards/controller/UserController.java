package com.example.bankcards.controller;

import com.example.bankcards.dto.UserDto;
import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.util.UserMapper;
import com.example.bankcards.entity.User;
import com.example.bankcards.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "User Controller", description = "Операции с пользователями")
public class UserController {

    final UserService service;
    final UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    @Operation(summary = "Создаёт нового пользователя")
    public UserDto createUser(@RequestBody UserDto userDto) {
        User user = mapper.toEntity(userDto);
        return mapper.toDto(service.createUser(user.getUsername()));

    }

    @GetMapping
    @Operation(summary = "Получить список всех пользователей")
    public Page<UserDto> getAllUsers(Pageable pageable){
        return service.getAllUsers(pageable).map(mapper::toDto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить пользователя по ID")
    public UserDto getUser(@PathVariable("id") long id) {
        User user = service.getUser(id);
        return mapper.toDto(user);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Изменить данные пользоввателя",
            description = "Единый метод для всех изменений")
    public UserDto updateUser(@PathVariable("id") long id, @RequestBody UserUpdateDto updateDto){
        return mapper.toDto(service.updateUser(id, updateDto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удаляет пользователя")
    public void deleteUser(@PathVariable("id") long id){
        service.deleteUser(id);
    }
}
