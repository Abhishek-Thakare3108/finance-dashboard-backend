package com.finance.dashboard.service.impl;

import com.finance.dashboard.dto.UserDto;
import com.finance.dashboard.entity.User;
import com.finance.dashboard.exception.DuplicateEmailException;
import com.finance.dashboard.exception.ResourceNotFoundException;
import com.finance.dashboard.repository.UserRepository;
import com.finance.dashboard.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto.Response createUser(UserDto.Request request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .status(User.Status.ACTIVE)
                .build();
        return toResponse(userRepository.save(user));
    }

    @Override
    public UserDto.Response updateUser(Long id, UserDto.UpdateRequest request) {
        User user = findById(id);
        user.setFullName(request.getFullName());
        user.setRole(request.getRole());
        return toResponse(userRepository.save(user));
    }

    @Override
    public UserDto.Response getUserById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public List<UserDto.Response> getAllUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public UserDto.Response activateUser(Long id) {
        User user = findById(id);
        user.setStatus(User.Status.ACTIVE);
        return toResponse(userRepository.save(user));
    }

    @Override
    public UserDto.Response deactivateUser(Long id) {
        User user = findById(id);
        user.setStatus(User.Status.INACTIVE);
        return toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(findById(id));
    }

    private User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private UserDto.Response toResponse(User user) {
        return UserDto.Response.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .status(user.getStatus())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
