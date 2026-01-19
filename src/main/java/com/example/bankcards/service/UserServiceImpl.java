package com.example.bankcards.service;

import com.example.bankcards.dto.RegisterRequest;
import com.example.bankcards.dto.UserUpdateDto;
import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.NameAlreadyTakenException;
import com.example.bankcards.exception.ResourceNotFoundException;
import com.example.bankcards.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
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
    public Page<User> getAllUsers(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    @Transactional
    public User updateUser(long id, UserUpdateDto updateDto) {
        User user = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        updateDto.getName().ifPresent(user::setUsername);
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

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        if (repository.findUserByUsername(registerRequest.getUsername()).isPresent()){
            throw new NameAlreadyTakenException("Имя уже занято");
        }
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        HashSet<Role> roles = new HashSet<>();
        roles.add(Role.USER);
        user.setRoles(roles);
        return repository.save(user);
    }
}
