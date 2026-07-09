package com.example.supplier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SuppliersModuleApplication {
	public static void main(String[] args) {
		SpringApplication.run(SuppliersModuleApplication.class, args);
	}
}
