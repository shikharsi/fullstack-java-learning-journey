package com.spring.config;

import com.spring.Alien;
import com.spring.Computer;
import com.spring.Desktop;
import com.spring.Laptop;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;;

@Configuration
@ComponentScan("com.spring")
public class AppConfig{
    
    // @Bean
    // public Alien alien(Computer com){            //com is autowire here       //@Qualifier("desktop") without comma    (@Qualifier("desktop" Computer com)
    //     Alien obj=new Alien();
    //     obj.setAge(35);
    //     obj.setCom(com);
    //     return obj;
    // }



    // //@Bean(name = {"com2","beast","chk"})
    // @Bean
    // @Scope("prototype")
    // public Desktop desktop(){
    //     return new Desktop();
    // }

    // @Bean
    // @Primary
    // public Laptop laptop(){
    //     return new Laptop();
    // }
}