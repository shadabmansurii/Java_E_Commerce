package com.example.e_Commerce_Practice_Project.service;

import com.example.e_Commerce_Practice_Project.dto.productDto.ProductRequestDto;
import com.example.e_Commerce_Practice_Project.dto.productDto.ProductResponseDto;
import com.example.e_Commerce_Practice_Project.dto.userDto.UserResponseDto;
import com.example.e_Commerce_Practice_Project.entity.Product;
import com.example.e_Commerce_Practice_Project.exception.ResourceNotFoundException;
import com.example.e_Commerce_Practice_Project.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public  ProductResponseDto createProduct( ProductRequestDto requestDto){

        Product product = new Product();

        product.setName(requestDto.getName());
        product.setPrice(requestDto.getPrice());
        product.setStock(requestDto.getStock());
        product.setDescription(requestDto.getDescription());

        Product saveProduct =  productRepository.save(product);

      return mapToResponseDto(saveProduct);
    }

    public ProductResponseDto getProductById(Long id){

        Product getProduct =  productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Product Not Found with id: " + id));
        return mapToResponseDto(getProduct);
    }

    public List<ProductResponseDto> getAllProduct(){
        return productRepository.findAll()
                .stream()
//                .map(this::mapToResponseDto )  // this is best practice
//                .collect(Collectors.toList());
                .map(product -> mapToResponseDto(product))
                .toList();
    }

    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto){
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product not found with id: " + id));

        existingProduct.setName(requestDto.getName());
        existingProduct.setPrice(requestDto.getPrice());
        existingProduct.setStock(requestDto.getStock());
        existingProduct.setDescription(requestDto.getDescription());

        Product updatedUser = productRepository.save(existingProduct);

        return mapToResponseDto(updatedUser);
    }

    public void deleteProduct(Long id){

        Product existingProduct = productRepository.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Product not found with id: " + id));

         productRepository.deleteById(id);
    }

    //MapToDto
    public ProductResponseDto mapToResponseDto(Product product){

        ProductResponseDto responseDto = new ProductResponseDto();

        responseDto.setId(product.getId());
        responseDto.setName(product.getName());
        responseDto.setPrice(product.getPrice());
        responseDto.setStock(product.getStock());
        responseDto.setDescription(product.getDescription());

        return responseDto;

    }
}
