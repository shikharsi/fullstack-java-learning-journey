package com.shikhar.SpringBootFirst.repo;

import org.springframework.stereotype.Repository;

import com.shikhar.SpringBootFirst.Model.Laptop;

@Repository
public class LaptopRepository {
    public void save(Laptop lap){
        System.out.println("Saved in database..");
    }
}
