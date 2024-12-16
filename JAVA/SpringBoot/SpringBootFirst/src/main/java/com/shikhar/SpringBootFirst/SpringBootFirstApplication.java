package com.shikhar.SpringBootFirst;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.shikhar.SpringBootFirst.Model.Alien;
import com.shikhar.SpringBootFirst.Model.Laptop;
import com.shikhar.SpringBootFirst.services.LaptopService;

@SpringBootApplication
public class SpringBootFirstApplication {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(SpringBootFirstApplication.class, args);
		System.out.println("Hello World");

		LaptopService service=context.getBean(LaptopService.class);
		
		Laptop lap=context.getBean(Laptop.class);
		
		service.addLaptop(lap);
		
		Alien obj=context.getBean(Alien.class);
		System.out.println(obj.getAge());
		
		obj.code();
	}

}
