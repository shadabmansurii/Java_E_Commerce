package com.example.e_Commerce_Practice_Project.controller;


import com.example.e_Commerce_Practice_Project.dto.productDto.ProductRequestDto;
import com.example.e_Commerce_Practice_Project.dto.productDto.ProductResponseDto;
import com.example.e_Commerce_Practice_Project.entity.Product;
import com.example.e_Commerce_Practice_Project.service.ProductService;
import com.example.e_Commerce_Practice_Project.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private  final ProductService productService ;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(@Valid @RequestBody ProductRequestDto requestDto){
      ProductResponseDto savedProduct =   productService.createProduct(requestDto);
      return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id){
        ProductResponseDto getProduct = productService.getProductById(id);
        return ResponseEntity.ok(getProduct);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProduct(){
         List<ProductResponseDto>  allProduct = productService.getAllProduct();
         return ResponseEntity.ok(allProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @RequestBody ProductRequestDto requestDto){

        ProductResponseDto updatedUser = productService.updateProduct(id,requestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
       return ResponseEntity.ok("Product Deleted Successfully");
    }
}
