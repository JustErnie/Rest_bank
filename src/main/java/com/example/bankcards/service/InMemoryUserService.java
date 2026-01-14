package com.example.bankcards.service;

import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InMemoryUserService implements UserService{

    final UserRepository repository;

    public InMemoryUserService(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User createUser(String name) {
        return repository.save(new User(name));
    }

    @Override
    public User getUser(long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @Override
    @Transactional
    public User updateUser(long id, UserUpdateDto updateDto) {
        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        updateDto.getName().ifPresent(user::setName);
        repository.save(user);
        return user;
    }

    @Override
    @Transactional
    public void deleteUser(long id) {
        Optional<User> optionalUser = repository.findById(id);
        optionalUser.orElseThrow(() -> new ResourceNotFoundException("User not found"));
        repository.deleteById(id);
    }
}
