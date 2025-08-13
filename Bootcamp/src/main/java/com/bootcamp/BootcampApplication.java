package com.bootcamp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.bootcamp", "com.example.producer", "com.example.consumer"})
@SpringBootApplication
public class BootcampApplication {

	
	
	public static void main(String[] args) {
		SpringApplication.run(BootcampApplication.class, args);
	}

}
