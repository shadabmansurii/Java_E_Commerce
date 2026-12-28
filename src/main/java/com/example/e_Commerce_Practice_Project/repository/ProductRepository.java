package com.example.e_Commerce_Practice_Project.repository;

import com.example.e_Commerce_Practice_Project.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {


}
