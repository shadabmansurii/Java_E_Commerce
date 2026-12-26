package com.example.e_Commerce_Practice_Project.controller;

import com.example.e_Commerce_Practice_Project.dto.UserRequestDto;
import com.example.e_Commerce_Practice_Project.dto.UserResponseDto;
import com.example.e_Commerce_Practice_Project.entity.User;
import com.example.e_Commerce_Practice_Project.enums.Role;
import com.example.e_Commerce_Practice_Project.repository.UserRepository;
import com.example.e_Commerce_Practice_Project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto requestDto){

       UserResponseDto savedUser =  userService.createUser(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id){

       UserResponseDto user =   userService.getUserById(id);

       return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUser(){

       List<UserResponseDto> user = userService.getAllUser();

        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id , @RequestBody UserRequestDto requestDto){
        UserResponseDto updatedUser = userService.updateUser(id,requestDto);

        return ResponseEntity.ok(updatedUser);
    }

    @PutMapping("/role/{id}")
    public ResponseEntity<UserResponseDto> updateUserRole(@PathVariable Long id, @RequestBody Role role){

        UserResponseDto updatedRole = userService.updateUserRole(id,role);

        return ResponseEntity.ok(updatedRole);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id){



        userService.deleteUserById(id);

        return ResponseEntity.ok("User deleted successfully");
    }

}
