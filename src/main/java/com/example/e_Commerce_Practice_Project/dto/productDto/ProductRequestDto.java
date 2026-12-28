package com.example.e_Commerce_Practice_Project.dto.productDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDto {


    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "please enter suitable price")
    @Positive
    private Double price;

    @NotNull(message = "please enter available stock")
    @Positive
    private Integer stock;

    @NotBlank(message = "please enter description  about the information of product")
    private String description;
}
