package com.example.bankcards.service;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    User createUser(String name);
    User getUser(long id);
    Page<User> getAllUsers(Pageable pageable);
    User updateUser(long id, UserUpdateDto updateDto);
    void deleteUser(long id);
    User registerUser(RegisterRequest registerRequest);
}
