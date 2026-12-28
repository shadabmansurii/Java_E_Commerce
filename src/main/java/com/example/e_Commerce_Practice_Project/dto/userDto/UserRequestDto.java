package com.example.e_Commerce_Practice_Project.dto.userDto;

import com.example.e_Commerce_Practice_Project.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDto {


    private Long id;

    @NotBlank(message = "name is required , please enter name ")
    @Size(min = 4 , max = 25 , message = "length of name is between 4 to 25")
    private String name;

    @Email(message = "Email is required, please enter correct mail")
    @NotBlank(message = "Email is required, please enter correct email")
    private String email;

    @NotBlank(message = "Password is required")
//    @Size(min = 4, max = 12,message = "please enter correct length of password between 4 to 12")
    private String password;

    private Role role;


}
