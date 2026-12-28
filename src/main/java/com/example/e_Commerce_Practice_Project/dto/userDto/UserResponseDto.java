package com.example.e_Commerce_Practice_Project.dto.userDto;

import com.example.e_Commerce_Practice_Project.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {

    private Long id;

    private String name;

    private String email;

    private Role role;
}
