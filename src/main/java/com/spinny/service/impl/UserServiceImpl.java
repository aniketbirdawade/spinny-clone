package com.spinny.service.impl;

import com.spinny.dto.UserDto;
import com.spinny.entity.User;
import com.spinny.exception.ResourceNotFoundException;
import com.spinny.repository.UserRepository;
import com.spinny.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // ─── Constructor Injection ────────────────────
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ─── Convert Entity to DTO ────────────────────
    private UserDto convertToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setFullName(user.getFullName());
        userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());
        userDto.setPhone(user.getPhone());
        userDto.setCity(user.getCity());
        userDto.setState(user.getState());
        userDto.setRole(user.getRole());
        return userDto;
    }

    // ─── Convert DTO to Entity ────────────────────
    private User convertToEntity(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setFullName(userDto.getFullName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhone(userDto.getPhone());
        user.setCity(userDto.getCity());
        user.setState(userDto.getState());
        user.setRole(userDto.getRole());
        return user;
    }

    // ─── Create User ──────────────────────────────
    @Override
    public UserDto createUser(UserDto userDto) {
        User user = convertToEntity(userDto);
        User savedUser = userRepository.save(user);
        return convertToDto(savedUser);
    }

    // ─── Get User By Id ───────────────────────────
    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));
        return convertToDto(user);
    }

    // ─── Get All Users ────────────────────────────
    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = new ArrayList<>();
        for (User user : users) {
            userDtos.add(convertToDto(user));
        }
        return userDtos;
    }

    // ─── Update User ──────────────────────────────
    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));

        existingUser.setFullName(userDto.getFullName());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setPassword(userDto.getPassword());
        existingUser.setPhone(userDto.getPhone());
        existingUser.setCity(userDto.getCity());
        existingUser.setState(userDto.getState());
        existingUser.setRole(userDto.getRole());

        User updatedUser = userRepository.save(existingUser);
        return convertToDto(updatedUser);
    }

    // ─── Delete User ──────────────────────────────
    @Override
    public void deleteUser(Long id) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));
        userRepository.delete(existingUser);
    }

}