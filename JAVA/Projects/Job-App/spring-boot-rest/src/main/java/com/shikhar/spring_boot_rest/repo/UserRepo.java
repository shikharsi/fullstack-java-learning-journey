package com.shikhar.spring_boot_rest.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shikhar.spring_boot_rest.model.User;

public interface UserRepo extends JpaRepository<User,Integer>{
    User findByUsername(String username);
}
