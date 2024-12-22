package com.spring;

import org.springframework.stereotype.Component;

@Component("com2")
public class Desktop implements Computer{
    public Desktop(){
        System.out.println("Desktop object created...");
    }

    public void compile(){
        System.out.println("Desktop Compiling...");
    }
}
