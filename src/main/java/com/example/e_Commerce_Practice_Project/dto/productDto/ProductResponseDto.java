package com.example.e_Commerce_Practice_Project.dto.productDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {

    private Long id;

    private String name;

    private Double price;

    private Integer stock;

    private String description;
}
