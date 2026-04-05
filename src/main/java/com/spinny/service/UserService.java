package com.spinny.service;

import com.spinny.dto.UserDto;
import java.util.List;

public interface UserService {

    // Create new user
    UserDto createUser(UserDto userDto);

    // Get user by id
    UserDto getUserById(Long id);

    // Get all users
    List<UserDto> getAllUsers();

    // Update user
    UserDto updateUser(Long id, UserDto userDto);

    // Delete user
    void deleteUser(Long id);

}