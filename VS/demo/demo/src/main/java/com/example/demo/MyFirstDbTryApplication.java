package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@SpringBootApplication
public class MyFirstDbTryApplication {
	
	@RequestMapping("/")
	String home() {
		return "Hola mundo desde VS";
	}
	
	 
	public static void main(String[] args) {
		SpringApplication.run(MyFirstDbTryApplication.class, args);
	}

}
