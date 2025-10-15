package com.example.user_service;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication(scanBasePackages = "com.example.user_service")
@EnableDiscoveryClient  // Registers this service with Eureka
@EnableFeignClients // Enables Feign clients for inter-service communication
public class UserService11Application {
	public static void main(String[] args) {
		SpringApplication.run(UserService11Application.class, args);
	}
}


