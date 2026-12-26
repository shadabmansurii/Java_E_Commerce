package com.example.e_Commerce_Practice_Project.repository;

import com.example.e_Commerce_Practice_Project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
