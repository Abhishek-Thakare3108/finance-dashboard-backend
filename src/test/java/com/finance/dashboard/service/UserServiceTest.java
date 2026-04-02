package com.finance.dashboard.service;

import com.finance.dashboard.dto.UserDto;
import com.finance.dashboard.entity.User;
import com.finance.dashboard.exception.DuplicateEmailException;
import com.finance.dashboard.exception.ResourceNotFoundException;
import com.finance.dashboard.repository.UserRepository;
import com.finance.dashboard.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository userRepository;
    @Mock PasswordEncoder passwordEncoder;
    @InjectMocks UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder().id(1L).fullName("Alice").email("alice@test.com")
                .password("encoded").role(User.Role.VIEWER).status(User.Status.ACTIVE).build();
    }

    @Test
    void createUser_success() {
        UserDto.Request req = new UserDto.Request();
        req.setFullName("Alice"); req.setEmail("alice@test.com");
        req.setPassword("pass123"); req.setRole(User.Role.VIEWER);

        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        when(userRepository.save(any())).thenReturn(user);

        UserDto.Response res = userService.createUser(req);
        assertThat(res.getEmail()).isEqualTo("alice@test.com");
    }

    @Test
    void createUser_duplicateEmail_throws() {
        UserDto.Request req = new UserDto.Request();
        req.setEmail("alice@test.com");
        when(userRepository.existsByEmail("alice@test.com")).thenReturn(true);
        assertThatThrownBy(() -> userService.createUser(req)).isInstanceOf(DuplicateEmailException.class);
    }

    @Test
    void getUserById_notFound_throws() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> userService.getUserById(99L)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getAllUsers_returnsList() {
        when(userRepository.findAll()).thenReturn(List.of(user));
        assertThat(userService.getAllUsers()).hasSize(1);
    }

    @Test
    void deactivateUser_setsInactive() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any())).thenReturn(user);
        UserDto.Response res = userService.deactivateUser(1L);
        verify(userRepository).save(argThat(u -> u.getStatus() == User.Status.INACTIVE));
    }

    @Test
    void deleteUser_callsDelete() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        userService.deleteUser(1L);
        verify(userRepository).delete(user);
    }
}
