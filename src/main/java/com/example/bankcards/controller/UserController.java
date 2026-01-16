package com.example.bankcards.controller;

import com.example.bankcards.dto.UserDto;
import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.util.UserMapper;
import com.example.bankcards.entity.User;
import com.example.bankcards.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    final UserService service;
    final UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public UserDto createUser(@RequestBody UserDto userDto) {
        User user = mapper.toEntity(userDto);
        return mapper.toDto(service.createUser(user.getUsername()));

    }

    @GetMapping
    public List<UserDto> getAllUsers(){
        return service.getAllUsers().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable("id") long id) {
        User user = service.getUser(id);
        return mapper.toDto(user);
    }

    @PutMapping("/{id}")
    public UserDto updateUser(@PathVariable("id") long id, @RequestBody UserUpdateDto updateDto){
        return mapper.toDto(service.updateUser(id, updateDto));
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable("id") long id){
        service.deleteUser(id);
    }
}
