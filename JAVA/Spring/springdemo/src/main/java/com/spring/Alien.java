package com.spring;

import java.beans.ConstructorProperties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Alien {

    @Value("33")
    private int age;

    @Autowired
    //@Qualifier("com2")
    private Computer com;

    public Alien(){
        System.out.println("Alien object created...");
    }

    @ConstructorProperties({"age","com"})
    public Alien(int age, Computer com){
        System.out.println("Parameterized Alien object created...");
        this.age=age;
        this.com=com;
    }

    public void code(){
        System.out.println("Coding...");
        com.compile();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // public Laptop getLap() {
    //     return lap;
    // }

    // public void setLap(Laptop lap) {
    //     this.lap = lap;
    // }

    public Computer getCom() {
        return com;
    }
    // @Autowired
    // @Qualifier("com2")
    public void setCom(Computer com) {
        this.com = com;
    }
}
