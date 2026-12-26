package com.example.e_Commerce_Practice_Project.service;

import com.example.e_Commerce_Practice_Project.dto.UserRequestDto;
import com.example.e_Commerce_Practice_Project.dto.UserResponseDto;
import com.example.e_Commerce_Practice_Project.entity.User;
import com.example.e_Commerce_Practice_Project.enums.Role;
import com.example.e_Commerce_Practice_Project.exception.ResourceNotFoundException;
import com.example.e_Commerce_Practice_Project.repository.UserRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDto createUser(UserRequestDto requestDto){


        User user = new User();

        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());
        user.setPassword(requestDto.getPassword());

        if(requestDto.getRole()==null){
            user.setRole(Role.USER);
        }
        else{
            user.setRole(requestDto.getRole());
        }

        User savedUser = userRepository.save(user);

        return mapToResponseDto(savedUser); // response dto hi dena h
    }

    public UserResponseDto getUserById(Long id){
        User getUser = userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User Not Found with id: " + id));

        return mapToResponseDto(getUser);
    }

    public List<UserResponseDto> getAllUser(){
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());

    }

    public UserResponseDto updateUser(Long id, UserRequestDto requestDto){

         User existingUser = userRepository.findById(id)
                         .orElseThrow(()-> new ResourceNotFoundException("User not found with id : " + id));


        existingUser.setName(requestDto.getName());
        existingUser.setPassword(requestDto.getPassword());

        User updatedUser =  userRepository.save(existingUser);

        return mapToResponseDto(updatedUser);
    }

    public UserResponseDto updateUserRole(Long id, Role role){
        User existingUser = userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with id : " + id));

            existingUser.setRole(role);

        User updatedRole  = userRepository.save(existingUser);

        return mapToResponseDto(updatedRole);

    }

    public void  deleteUserById(Long id){

        User existingUser = userRepository.findById(id)
                        .orElseThrow(()->new ResourceNotFoundException("User not found with id: " + id));

         userRepository.delete(existingUser);
    }

    private UserResponseDto mapToResponseDto(User user){
        UserResponseDto responseDto = new UserResponseDto();

        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setEmail(user.getEmail());
        responseDto.setRole(user.getRole());

        return responseDto;
    }
}
