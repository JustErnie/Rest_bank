package com.example.bankcards.service;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.entity.User;

import java.util.List;

public interface UserService {

    User createUser(String name);
    User getUser(long id);
    List<User> getAllUsers();
    User updateUser(long id, UserUpdateDto updateDto);
    void deleteUser(long id);
    User registerUser(RegisterRequest registerRequest);
}
