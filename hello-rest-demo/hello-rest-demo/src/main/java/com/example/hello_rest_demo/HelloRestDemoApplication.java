package com.example.hello_rest_demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:country.xml")
public class HelloRestDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloRestDemoApplication.class, args);
	}
	
}
