package com.shikhar.SpringBootFirst.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shikhar.SpringBootFirst.Model.Laptop;
import com.shikhar.SpringBootFirst.repo.LaptopRepository;

@Service
public class LaptopService {
    @Autowired
    private LaptopRepository repo;

    public void addLaptop(Laptop lap){
        System.out.println("Method called..");
        repo.save(lap);
    }

    public boolean isGoodForPrig(Laptop lap){
        return true;
    }
}
