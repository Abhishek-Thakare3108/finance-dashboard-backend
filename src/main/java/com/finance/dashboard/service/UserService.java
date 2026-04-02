package com.finance.dashboard.service;

import com.finance.dashboard.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto.Response createUser(UserDto.Request request);
    UserDto.Response updateUser(Long id, UserDto.UpdateRequest request);
    UserDto.Response getUserById(Long id);
    List<UserDto.Response> getAllUsers();
    UserDto.Response activateUser(Long id);
    UserDto.Response deactivateUser(Long id);
    void deleteUser(Long id);
}
