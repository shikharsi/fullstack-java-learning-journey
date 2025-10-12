package com.shikhar.springEcom.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloConroller {

    @GetMapping("hello")
    public String greet(){
        return "Welcome to the world!!";
    }
}
